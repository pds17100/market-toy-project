package toyproject.market.backend.service;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.login.SessionConst;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final RedisTemplate<String, Object> redisTemplate;

    /**
     *  로그인 시 세션 생성 및 쿠키 설정
     */
    public String createSession(String email, HttpServletResponse response) {

        try {

            String existingSessionId = (String) redisTemplate.opsForValue().get(email);
            String sessionId;

            // 세션이 이미 존재하면 기존 sessionId를 유지하고 TTL만 갱신
            if (existingSessionId != null) {
                sessionId = existingSessionId;
                redisTemplate.opsForValue().set(sessionId, email, 7, TimeUnit.DAYS);
                redisTemplate.opsForValue().set(email, sessionId, 7, TimeUnit.DAYS);
            } else {
                // 새로운 세션 생성
                sessionId = UUID.randomUUID().toString();
                redisTemplate.opsForValue().set(sessionId, email, 7, TimeUnit.DAYS);
                redisTemplate.opsForValue().set(email, sessionId, 7, TimeUnit.DAYS);
            }

            // 쿠키 설정
            createSessionCookie(sessionId, response);

            return sessionId;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("세션 생성 실패");
        }

    }

    /**
     * 세션 쿠키 생성 (개발 환경 = Lax, 배포 환경 = Secure 설정, None)
     */
    private void createSessionCookie(String sessionId, HttpServletResponse response) {
        //직접 setHeader 코드로 대체
/*      Cookie sessionCookie = new Cookie(SessionConst.SESSION_ID, sessionId);
        sessionCookie.setPath("/");
        sessionCookie.setHttpOnly(true);
        sessionCookie.setSecure(false);
        sessionCookie.setMaxAge(7 * 24 * 60 * 60); // 7일 (초 단위)
        response.addCookie(sessionCookie);*/

        //개발환경에서는 Secure 지우고 SameSite=Lax 설정
        response.setHeader("Set-Cookie",
                SessionConst.SESSION_ID + "=" + sessionId +
                        "; Path=/; Max-Age=" + (7 * 24 * 60 * 60) +
                        "; HttpOnly; SameSite=Lax");


        //배포할때는 Secure과 SameSite=None 설정!!
/*        response.setHeader("Set-Cookie",
                SessionConst.SESSION_ID + "=" + sessionId +
                        "; Path=/; Max-Age=" + (7 * 24 * 60 * 60) +
                        "; HttpOnly; Secure; SameSite=None");*/

    }



    /**
     *  쿠키로 이메일 찾기
     */
    public String getUserFromSession(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (SessionConst.SESSION_ID.equals(cookie.getName())) {
                    String sessionId = cookie.getValue();
                    return (String) redisTemplate.opsForValue().get(sessionId);
                }
            }
        }
        return null;
    }

    /**
     *  로그인 검증
     */
    public boolean isLoggedIn(HttpServletRequest request) {
        return getUserFromSession(request) != null;
    }


    /**
     *  쿠키로 세션 id 출력
     */
    public String getSessionId(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (SessionConst.SESSION_ID.equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }


    /**
     * 로그아웃 처리
     */
    public boolean logout(String sessionId, HttpServletResponse response) {
        if (sessionId == null || sessionId.trim().isEmpty()) {
            return false;
        }

        try {
            // Redis에서 세션 데이터 삭제
            String email = (String) redisTemplate.opsForValue().get(sessionId);
            if (email != null) {
                 redisTemplate.delete(email);
            }
            // sessionId로 저장된 데이터 삭제
            redisTemplate.delete(sessionId);

            // 쿠키 삭제
            clearSessionCookie(response);

            return true;
        } catch (Exception e) {
            // 로그 기록
            System.err.println("로그아웃 중 오류 발생: " + e.getMessage());
            return false;
        }

    }

    /**
     * 세션 쿠키 삭제
     */
    private void clearSessionCookie(HttpServletResponse response) {
        Cookie sessionCookie = new Cookie(SessionConst.SESSION_ID, "");
        sessionCookie.setPath("/");
        sessionCookie.setMaxAge(0);
        sessionCookie.setHttpOnly(true); // 보안 강화
        response.addCookie(sessionCookie);
    }



}



