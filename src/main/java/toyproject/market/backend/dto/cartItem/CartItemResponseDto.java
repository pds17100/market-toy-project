package toyproject.market.backend.dto.cartItem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.dto.item.ItemResponseDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemResponseDto {

    private Long cartItemId;
    private int quantity;
    private ItemResponseDto item;

/*    private Long cartItemId;
    private Long itemId;
    private String itemName;
    private int originalPrice;
    private int discountedPrice;
    private boolean discountActive;
    private int quantity;
    private String imageUrl;
    private String explains;*/

}
