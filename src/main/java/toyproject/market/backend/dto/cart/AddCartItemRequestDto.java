package toyproject.market.backend.dto.cart;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddCartItemRequestDto {
    private Long itemId;
    private int quantity;
}
