package toyproject.market.backend.dto.payment;

import lombok.Data;

import java.util.List;

@Data
public class PaymentPrepareRequestDto {
    private List<Long> cartItemIds;

}
