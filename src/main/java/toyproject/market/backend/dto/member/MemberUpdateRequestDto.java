package toyproject.market.backend.dto.member;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MemberUpdateRequestDto {

    private String address;
    private String phone;
}
