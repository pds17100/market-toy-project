package toyproject.market.backend.dto.member;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MemberResponseDto {    //출력용(비밀번호제외)

    private Long id;
    private String name;
    private String address;
    private String email;
    private String phone;
    private Role role;

    public static MemberResponseDto from(Member member) {  //Member 엔티티 -> Dto
        return new MemberResponseDto(
                member.getId(),
                member.getName(),
                member.getAddress(),
                member.getEmail(),
                member.getPhone(),
                member.getRole());
    }

    public void toDto(MemberRequestDto memberRequestDto) {  //Member 엔티티 -> Dto
        this.name = memberRequestDto.getName();
        this.address = memberRequestDto.getAddress();
        this.email = memberRequestDto.getEmail();
    }

/*    public MemberResponseDto(MemberUpdateRequestDto requestDto) {
        this.name = requestDto.getName();
        this.email = requestDto.getAddress();
    }*/


}
