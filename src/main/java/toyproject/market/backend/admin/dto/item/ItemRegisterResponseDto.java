package toyproject.market.backend.admin.dto.item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemRegisterResponseDto {
    private Long itemId;
    private String itemName;
    private String message;

}
