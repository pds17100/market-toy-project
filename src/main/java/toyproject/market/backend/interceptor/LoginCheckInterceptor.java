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


//@Configuration
@Component
@RequiredArgsConstructor
public class LoginCheckInterceptor implements HandlerInterceptor {

    private final SessionService sessionService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String requestURI = request.getRequestURI();
        boolean isApiRequest = requestURI.startsWith("/api/");

        //로그인 체크
        if (!sessionService.isLoggedIn(request)) {
            if (isApiRequest) {
                //api 요청 : JSON 응답
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"message\":\"로그인이 필요합니다.\"}");
            } else {
                //웹 요청 : 리다이렉트
                response.sendRedirect("/login");
            }
            return false;
        }

        return true;

/*        String requestURI = request.getRequestURI();

        if (requestURI.equals("/login") || requestURI.equals("/api/login")) {
            return true;
        }

        Object loginMember = request.getSession().getAttribute(SessionConst.SESSION_ID);


        if (loginMember == null) {
            response.sendRedirect("/login");
            return false;
        }

        return true;*/


    }


}
