package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;
import toyproject.market.backend.repository.MemberRepository;

@Component
@RequiredArgsConstructor
public class InitMember {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initMember() {
        initAdmin();
        initUser();
    }

    public void initAdmin() {

        String password = passwordEncoder.encode("1256");

        Member adminMember = new Member(
                "박동수",
                "구미",
                "admin@1256",
                password,
                "010-6810-1256",
                Role.ADMIN);

        memberRepository.save(adminMember);
    }

    public void initUser() {

        String password = passwordEncoder.encode("1234");

        Member userMember = new Member(
                "강지연",
                "서울",
                "jiyeon@1256",
                password,
                "010-3453-0311",
                Role.USER);

        memberRepository.save(userMember);
    }


}
