package toyproject.market.backend.dto.order;

import lombok.Data;
import toyproject.market.backend.domain.Order;

import java.time.LocalDateTime;

@Data
public class OrderResponseDto {
    private Long orderId;
    private LocalDateTime orderDate;
    private int totalPrice;

    public OrderResponseDto(Order order) {
        this.orderId = order.getId();
        this.orderDate = order.getOrderDate();
        this.totalPrice = order.getTotalPrice();
    }
}
