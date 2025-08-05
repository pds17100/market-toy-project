package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.login.LoginRequestDto;
import toyproject.market.backend.dto.login.LoginResponseDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.LoginService;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LoginApiController {

    private final LoginService loginService;
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     *  로그인 시도 후 로그인 정보가 맞으면 redis에 sessionId와 email을 저장
     */
    @Operation(summary = "로그인", description = "로그인 입니다.")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto, HttpServletResponse response) {
        LoginResponseDto loginMember = loginService.login(loginRequestDto);

        if (!loginMember.getRsltCd().equals("200")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(loginMember);
        }

        String existingSessionId = (String) redisTemplate.opsForValue().get(loginMember.getEmail());

        //세션이 이미 존재 하면 기존 sessionId를 유지하고 TTL만 갱신, sessionId와 email 양방향 저장
        if (existingSessionId != null) {
            redisTemplate.opsForValue().set(existingSessionId, loginMember.getEmail(), 7, TimeUnit.DAYS);
            redisTemplate.opsForValue().set(loginMember.getEmail(), existingSessionId, 7, TimeUnit.DAYS);
            loginMember.setSessionId(existingSessionId);
        } else {

            String newSessionId = UUID.randomUUID().toString();
            loginMember.setSessionId(newSessionId);
            //key : sessionId, value : email 저장, TTL 7일 설정 (만료 시간)
            //key : email, value : sessionId 저장, TTL 7일 설정 (만료 시간)
            redisTemplate.opsForValue().set(loginMember.getSessionId(), loginMember.getEmail(), 7, TimeUnit.DAYS);
            redisTemplate.opsForValue().set(loginMember.getEmail(), loginMember.getSessionId(), 7, TimeUnit.DAYS);
        }

        //sessionId를 쿠키로 브라우저에 전달
        Cookie sessionCookie = new Cookie(SessionConst.SESSION_ID, loginMember.getSessionId());
        sessionCookie.setPath("/");
        sessionCookie.setHttpOnly(true);    //자동으로 요청에 쿠키가 담김
        response.addCookie(sessionCookie);

        return ResponseEntity.ok(loginMember);
    }


    /**
     * 로그아웃
     */
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@CookieValue(value = "sessionId", required = false) String sessionId, HttpServletResponse response) {

        //redis 에서 세션 삭제
        if (sessionId != null) {
            String email = (String) redisTemplate.opsForValue().get(sessionId);
            if (email != null) {
                redisTemplate.delete(email);
            }

            redisTemplate.delete(sessionId);

            //쿠키삭제
            Cookie sessionCookie = new Cookie("sessionId", null);
            sessionCookie.setPath("/");
            sessionCookie.setMaxAge(0);
            response.addCookie(sessionCookie);

        }

        return ResponseEntity.ok().body("로그아웃 성공");
    }

}
