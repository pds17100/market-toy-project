package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        //이메일 존재 검증
        Optional<Member> memberOpt = memberRepository.findByEmail(loginRequestDto.getEmail());

        if (memberOpt.isEmpty()) {
            return LoginResponseDto.memberNotFound();
        }

        Member member = memberOpt.get();


        //비밀번호 검증
        if (!passwordEncoder.matches(loginRequestDto.getPassword(), member.getPassword())) {
            return LoginResponseDto.invalidPassword();
        }

        String sessionId = UUID.randomUUID().toString();

        //성공
            return LoginResponseDto.success(sessionId, member.getEmail());
        }

}

