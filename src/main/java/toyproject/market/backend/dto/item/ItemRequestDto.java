package toyproject.market.backend.dto.item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.domain.Item;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemRequestDto {

    private String name;
    private String brand;
    private int price;
    private int stockQuantity;
    private String explains;

    private Integer discountRate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

/*    public ItemRequestDto(Item item) {
        this.name = item.getName();
        this.price = item.getPrice();
        this.stockQuantity = item.getStockQuantity();
    }*/

    public ItemRequestDto(Item item) {
        this.name = item.getName();
        this.brand = item.getBrand();
        this.price = item.getPrice();
        this.stockQuantity = item.getStockQuantity();
        this.explains = item.getExplains();
    }

/*    public ItemRequestDto(Item item) {
        this.name = item.getName();
        this.price = item.getPrice();
        this.stockQuantity = item.getStockQuantity();
        this.discountRate = item.getDiscount().getDiscountRate();
        this.startDate = item.getDiscount().getStartDate();
        this.endDate = item.getDiscount().getEndDate();
    }*/

    public Item toEntity() {    //Dto -> Entity
        return new Item(name, brand, price, stockQuantity);
    }


}
