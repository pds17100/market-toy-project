package toyproject.market.backend.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
@RequiredArgsConstructor
@Slf4j
public class HomeController {

    private final RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/")
    public String homeLogin(
            @CookieValue(value = "sessionId", required = false) String sessionId, Model model) {

        if (sessionId == null) {
            return "home";
        }

        String loginMember = (String) redisTemplate.opsForValue().get(sessionId);
        log.info("loginMember : {}", loginMember);

        if (loginMember == null) {
            return "home";
        }

        //세션이 유지되면 로그인홈으로 이동
        model.addAttribute("member", loginMember);
        return "loginHome";

    }


}
