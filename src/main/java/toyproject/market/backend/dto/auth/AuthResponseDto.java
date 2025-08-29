package toyproject.market.backend.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDto {

    private boolean isLoggedIn;
    private String email;

    public AuthResponseDto(boolean isLoggedIn) {
        this.isLoggedIn = isLoggedIn;
        this.email = null;
    }
}
