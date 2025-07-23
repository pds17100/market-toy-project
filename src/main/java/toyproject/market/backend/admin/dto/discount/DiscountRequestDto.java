package toyproject.market.backend.admin.dto.discount;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DiscountRequestDto {

    private Long itemId;
    private Integer discountRate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
