package toyproject.market.backend.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.service.SessionService;

@Component
@RequiredArgsConstructor
public class AdminCheckInterceptor implements HandlerInterceptor {

    private final SessionService sessionService;
    private final MemberRepository memberRepository;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        try {
            // ✅ 세션에서 이메일 가져오기
            String email = sessionService.getUserFromSession(request);
            if (email == null) {
                sendUnauthorized(response);
                return false;
            }

            // ✅ DB에서 Member 조회
            Member member = memberRepository.findByEmail(email)
                    .orElse(null);

            if (member == null) {
                sendUnauthorized(response);
                return false;
            }

            // ✅ 관리자 권한 확인
            if (!"ADMIN".equals(member.getRole().name())) {
                sendForbidden(response);
                return false;
            }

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





}
