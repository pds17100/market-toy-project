package toyproject.market.backend.dto.login;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import toyproject.market.backend.domain.Member;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDto {

    @Email(message = "올바른 이메일 형식이 아닙니다.")
    private String email;

    private String password;

}
