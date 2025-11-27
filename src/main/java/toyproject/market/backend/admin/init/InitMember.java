package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;
import toyproject.market.backend.repository.MemberRepository;

@Component
@RequiredArgsConstructor
@Profile("docker")
public class InitMember {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initMember() {
        if (memberRepository.count() == 0) {
            initAdmin();
            initUser1();
            initUser2();
        }
    }

    public void initAdmin() {

        String password = passwordEncoder.encode("1234");

        Member adminMember = new Member(
                "박동수",
                "구미",
                "admin@1256",
                password,
                "010-0000-0000",
                Role.ADMIN);

        memberRepository.save(adminMember);
    }

    public void initUser1() {

        String password = passwordEncoder.encode("1234");

        Member userMember = new Member(
                "강지연",
                "서울",
                "jiyeon@1234",
                password,
                "010-1111-2222",
                Role.USER);

        memberRepository.save(userMember);
    }

    public void initUser2() {

        String password = passwordEncoder.encode("1234");

        Member userMember = new Member(
                "이형석",
                "송정동",
                "brostone@1234",
                password,
                "010-1234-5678",
                Role.USER);

        memberRepository.save(userMember);
    }


}
