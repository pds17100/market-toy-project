package toyproject.market.backend.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.dto.member.MemberRequestDto;
import toyproject.market.backend.dto.member.MemberResponseDto;
import toyproject.market.backend.service.MemberService;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class MemberApiControllerTest {

    @Autowired
    private MemberService memberService;

    @Test
    void 회원가입() {
        //given
        MemberRequestDto member1 = new MemberRequestDto("이형석", "송정동", "brostone@123", "123", "010-1234-5678");
        //when
        MemberResponseDto joinMember = memberService.join(member1);
        //then
        assertThat(joinMember.getEmail()).isEqualTo("brostone@123");
    }

    @Test
    void 중복이메일_회원가입_예외처리() {
        //given
        MemberRequestDto member1 = new MemberRequestDto("이형석", "송정동", "brostone@123", "123", "010-1234-5678");
        MemberRequestDto member2 = new MemberRequestDto("홍길동", "형곡동", "brostone@123", "123", "010-1234-5678");
        //when
        MemberResponseDto joinMember = memberService.join(member1);
        //then
        assertThatThrownBy(() -> memberService.join(member2))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("이미 존재 하는 이메일 입니다.");
    }


}