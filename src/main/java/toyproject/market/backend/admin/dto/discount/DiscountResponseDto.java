package toyproject.market.backend.admin.dto.discount;

import lombok.Data;
import toyproject.market.backend.domain.Discount;

import java.time.LocalDateTime;

@Data
public class DiscountResponseDto {
    private Long discountId;
    private Long itemId;
    private String itemName;
    private Integer discountRate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean active;


    public DiscountResponseDto(Discount discount) {
        this.discountId = discount.getId();
        this.itemId = discount.getItem().getId();
        this.itemName = discount.getItem().getName();
        this.discountRate = discount.getDiscountRate();
        this.startDate = discount.getStartDate();
        this.endDate = discount.getEndDate();
        this.active = discount.isActive();
    }


}
