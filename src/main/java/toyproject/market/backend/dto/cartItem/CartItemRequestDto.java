package toyproject.market.backend.dto.cartItem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemRequestDto {

    private String email;
    private Long itemId;
    private int quantity;

}
