package toyproject.market.backend.dto.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class LoginResponseDto implements Serializable {

    private String sessionId;

    private String email;

/*    public LoginResponseDto from(Member member) {   //Member 엔티티 -> Dto
        return new LoginResponseDto(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getRole()
        );
    }*/

}
