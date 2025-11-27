package toyproject.market.backend.dto.cart;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CartResponseDto {
    private String message;
    private String rsltCd;

}
