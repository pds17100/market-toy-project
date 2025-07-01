package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.dto.login.LoginRequestDto;
import toyproject.market.backend.dto.login.LoginResponseDto;
import toyproject.market.backend.repository.MemberRepository;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Transactional
public class LoginService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisTemplate<String, String> redisTemplate;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Member member = memberRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 이메일입니다."));

        if (!passwordEncoder.matches(loginRequestDto.getPassword(), member.getPassword())) {
            throw new IllegalStateException("비밀번호가 일치하지 않습니다.");
        }

/*        String existingSessionId = (String) redisTemplate.opsForValue().get(loginRequestDto.getEmail());

        String sessionId;
        if (existingSessionId != null) {
            // 기존 세션이 있다면 해당 sessionId를 재사용하고 TTL 갱신
            sessionId = existingSessionId;
            redisTemplate.opsForValue().set(sessionId, loginRequestDto.getEmail(), 7, TimeUnit.DAYS);
        } else {
            // 세션이 없다면 새로 sessionId를 생성하고 저장
            sessionId = UUID.randomUUID().toString();
            redisTemplate.opsForValue().set(sessionId, loginRequestDto.getEmail(), 7, TimeUnit.DAYS);
        }*/

        String sessionId = UUID.randomUUID().toString();

            return new LoginResponseDto(sessionId, member.getEmail());
        }

}

