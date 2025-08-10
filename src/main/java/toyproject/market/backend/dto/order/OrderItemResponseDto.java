package toyproject.market.backend.dto.order;

import lombok.Data;
import toyproject.market.backend.domain.OrderItem;

@Data
public class OrderItemResponseDto {

    private Long itemId;
    private String itemName;
    private int orderPrice;
    private int quantity;
    private int itemTotalPrice;


    public OrderItemResponseDto(OrderItem orderItem) {
        this.itemId = orderItem.getItem().getId();
        this.itemName = orderItem.getItem().getName();
        this.orderPrice = orderItem.getOrderPrice();
        this.quantity = orderItem.getQuantity();
        this.itemTotalPrice = orderItem.getTotalPrice();
    }
}
