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

        try {
            Object sessionValue = request.getSession().getAttribute(SessionConst.SESSION_ID);

            if (!(sessionValue instanceof Member)) {
                // 로그인 안됨
                sendUnauthorized(response);
                return false;
            }

            Member member = (Member) sessionValue;

            if (!"ADMIN".equals(member.getRole().name())) {
                // 관리자 권한 없음
                sendForbidden(response);
                return false;
            }

            // 로그인 & 관리자 권한 모두 OK
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            sendServerError(response, "서버 오류 발생");
            return false;
        }
    }

    private void sendUnauthorized(HttpServletResponse response) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\":\"로그인이 필요합니다.\"}");
    }

    private void sendForbidden(HttpServletResponse response) throws Exception {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\":\"관리자 권한이 필요합니다.\"}");
    }

    private void sendServerError(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\":\"" + message + "\"}");
    }


/*    @Override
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
    }*/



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
