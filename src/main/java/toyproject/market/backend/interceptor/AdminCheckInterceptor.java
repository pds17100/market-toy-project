package toyproject.market.backend.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.login.SessionConst;

@Component
public class AdminCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        Object adminMember = request.getSession().getAttribute(SessionConst.SESSION_ID);

        boolean isApiRequest = request.getRequestURI().startsWith("/api/");

        if (adminMember == null) {
            if (isApiRequest) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"message\":\"로그인이 필요합니다.\"}");
            } else {
//                response.sendRedirect("/login");
            }
            return false;
        }

        Member member = (Member) adminMember;

        if (!member.getRole().name().equals("ADMIN")) {
            if (isApiRequest) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"message\":\"관리자 권한이 필요합니다.\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("관리자 권한이 필요 합니다.");
            }
            return false;
        }

        return true;
    }



/*    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Object adminMember = request.getSession().getAttribute(SessionConst.SESSION_ID);

        if (adminMember == null) {
            response.sendRedirect("/login");
            return false;
        }

        Member member = (Member) adminMember;

        if (!member.getRole().name().equals("ADMIN")) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("관리자 권한이 필요 합니다.");
            return false;
        }

        return true;
    }*/


}
