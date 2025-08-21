package toyproject.market.backend.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.dto.login.LoginRequestDto;
import toyproject.market.backend.dto.login.LoginResponseDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.service.LoginService;

import java.util.Optional;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
@Slf4j
public class LoginController {

    private final LoginService loginService;
    private final RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/login")   //로그인폼
    public String loginForm(@ModelAttribute("loginRequestDto") LoginRequestDto loginRequestDto) {
        return "login/loginForm";
    }

/*    @PostMapping("/login")  //로그인시도
    public String login(@Valid @ModelAttribute("loginRequestDto") LoginRequestDto loginRequestDto, BindingResult bindingResult,
                                @RequestParam(name = "redirectURL", defaultValue = "/") String redirectURL,
                                HttpServletResponse response) {
        if (bindingResult.hasErrors()) {
            return "login/loginForm";
        }

        LoginResponseDto loginMember = loginService.login(loginRequestDto);

        if (loginMember == null) {
            bindingResult.reject("loginFail", "이메일 또는 비밀번호가 맞지 않습니다.");
            return "login/loginForm";
        }

        redisTemplate.opsForValue().set(loginMember.getSessionId(), loginMember.getEmail()); //redis에 key는 sessionId고 value는 email 저장

        Cookie sessionCookie = new Cookie(SessionConst.SESSION_ID, loginMember.getSessionId());
        sessionCookie.setPath("/");
        sessionCookie.setHttpOnly(true);    //자동으로 요청에 쿠키가 담김
//        sessionCookie.setMaxAge(1800);    //브라우저가 닫혀도 쿠키가 삭제되지 않는다.
        response.addCookie(sessionCookie);

        return "redirect:" + redirectURL;
    }*/


/*    @PostMapping("/logout")
    public String logout(@CookieValue(value = "sessionId", required = false) String sessionId, HttpServletResponse response) {

        //redis 에서 세션 삭제
        if (sessionId != null) {
            redisTemplate.delete(sessionId);

            //쿠키삭제
            Cookie sessionCookie = new Cookie("sessionId", null);
            sessionCookie.setPath("/");
            sessionCookie.setMaxAge(0);
            response.addCookie(sessionCookie);

        }
        return "redirect:/";
    }*/

}
