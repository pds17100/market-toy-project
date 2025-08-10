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

    private String rsltDesc;

    private String rsltCd;

    private String email;

    private String sessionId;

    /**
     *  로그인 실패
     */
    public LoginResponseDto(String rsltDesc, String rsltCd) {
        this.rsltDesc = rsltDesc;
        this.rsltCd = rsltCd;
        this.email = null;
        this.sessionId = null;
    }


    public static LoginResponseDto success(String sessionId, String email) {
        return new LoginResponseDto("로그인 성공", "200", email, sessionId);
    }

    public static LoginResponseDto memberNotFound() {
        return new LoginResponseDto("존재하지 않는 이메일 입니다.", "401");
    }

    public static LoginResponseDto invalidPassword() {
        return new LoginResponseDto("비밀번호가 일치하지 않습니다.", "402");
    }

}
