package toyproject.market.backend.dto.member;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;

@Getter
@Setter
@NoArgsConstructor
public class MemberRequestDto { //입력용

    @Schema(description = "이름", example = "박동수")
    private String name;
    @Schema(description = "주소", example = "구미")
    private String address;
    @Schema(description = "이메일", example = "email@1234")
    private String email;
    @Schema(description = "비밀번호", example = "password123")
    private String password;
    @Schema(description = "전화번호", example = "010-1234-5678")
    private String phone;

//    private Role role;

    public Member toEntity() {  //Dto -> Member 엔티티
        return new Member(name, address, email, password, phone, Role.USER);
    }

    public MemberRequestDto(String name, String address, String email, String password, String phone) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }
}
