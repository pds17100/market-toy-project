package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisSessionService {

    private final RedisTemplate<String, Object> redisTemplate;

    /**
     *  sessionId로 email 찾아서 반환
     */
    public String getEmailFromSessionId(String sessionId) {
        String email = (String) redisTemplate.opsForValue().get(sessionId);
        if (email == null) {
            throw new IllegalStateException("세션이 만료되거나 유효하지 않습니다.");
        }
        return email;
    }
}
