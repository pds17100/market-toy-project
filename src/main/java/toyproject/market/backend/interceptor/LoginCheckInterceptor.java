package toyproject.market.backend.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.SessionService;

@Component
@RequiredArgsConstructor
public class LoginCheckInterceptor implements HandlerInterceptor {

    private final SessionService sessionService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        //OPTIONS 요청은 통과시키기
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 로그인 체크
        if (!sessionService.isLoggedIn(request)) {
            sendUnauthorized(response);
            return false;
        }

        return true;

    }

    private void sendUnauthorized(HttpServletResponse response) throws Exception {
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\":\"로그인이 필요합니다.\"}");
    }



}
