package toyproject.market.backend.admin.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AdminCreateDto {

    private String name;
    private String address;
    private String email;
    private String password;
    private String phone;

}
