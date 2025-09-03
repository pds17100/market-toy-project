package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.ResponseDto;
import toyproject.market.backend.dto.login.LoginRequestDto;
import toyproject.market.backend.dto.login.LoginResponseDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.LoginService;
import toyproject.market.backend.service.SessionService;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class LoginApiController {

    private final LoginService loginService;
    private final SessionService sessionService;

    /**
     * 로그인 시도 후 로그인 정보가 맞으면 redis에 sessionId와 email을 저장
     */
    @Operation(summary = "로그인", description = "로그인 입니다.")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto, HttpServletResponse response) {
        try {
            LoginResponseDto loginMember = loginService.login(loginRequestDto);

            if (!loginMember.getRsltCd().equals("200")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(loginMember);
            }

            String sessionId = sessionService.createSession(loginMember.getEmail(), response);
            loginMember.setSessionId(sessionId);
            return ResponseEntity.ok(loginMember);
        } catch (Exception e) {
            e.printStackTrace();
            LoginResponseDto errorResponse = new LoginResponseDto("서버 오류 발생", "500");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }

    }

    /**
     * 로그아웃 - SessionService 사용
     */
    @Operation(summary = "로그아웃", description = "로그아웃 입니다.")
    @PostMapping("/logout")
    public ResponseEntity<ResponseDto<Void>> logout(HttpServletRequest request, HttpServletResponse response) {
        String sessionId = sessionService.getSessionId(request);

        if (sessionId == null) {
            return ResponseEntity.ok(new ResponseDto<>("이미 로그아웃 상태입니다.", "200", null));
        }

        boolean logoutSuccess = sessionService.logout(sessionId, response);

        if (logoutSuccess) {
            return ResponseEntity.ok(new ResponseDto<>("로그아웃 성공", "200", null));
        } else {
            return ResponseEntity.ok(new ResponseDto<>("로그아웃 처리 중 오류가 발생했습니다.", "500", null));
        }
    }

}
