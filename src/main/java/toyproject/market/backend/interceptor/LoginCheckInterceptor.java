/*
package toyproject.market.backend.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import toyproject.market.backend.login.SessionConst;


@Configuration
public class LoginCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String requestURI = request.getRequestURI();

        if (requestURI.equals("/login") || requestURI.equals("/api/login")) {
            return true;
        }

        Object loginMember = request.getSession().getAttribute(SessionConst.SESSION_ID);


        if (loginMember == null) {
            response.sendRedirect("/login");
            return false;
        }

        return true;
    }


}
*/
