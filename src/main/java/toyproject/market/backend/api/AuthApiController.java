package toyproject.market.backend.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.service.SessionService;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthApiController {

    private final SessionService sessionService;

    @GetMapping("/check")
    public ResponseEntity<?> checkLoginStatus(HttpServletRequest request) {
        boolean isLoggedIn = sessionService.isLoggedIn(request);
        return ResponseEntity.ok(Map.of("로그인 되었습니다.", isLoggedIn));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            @CookieValue(value = "sessionId", required = false) String sessionId, HttpServletResponse response) {

        try {
            if (sessionId == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of(
                                "success", false,
                                "message", "로그인 상태가 아닙니다."
                        ));
            }

            boolean logoutSuccess = sessionService.logout(sessionId, response);

            return ResponseEntity.ok()
                    .body(Map.of(
                            "success", logoutSuccess,
                            "message", logoutSuccess ? "로그아웃 성공" : "로그아웃 실패"
                    ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "success", false,
                            "message", "서버 오류가 발생했습니다."
                    ));
        }

    }


}
