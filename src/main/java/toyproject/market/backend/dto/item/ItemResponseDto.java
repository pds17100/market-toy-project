package toyproject.market.backend.dto.item;

import lombok.AllArgsConstructor;
import lombok.Data;
import toyproject.market.backend.domain.Item;

@Data
@AllArgsConstructor
public class ItemResponseDto {

    private Long id;
    private String name;
    private String brand;
    private int price;
    private int stockQuantity;
    private String imageUrl;
    private String explains;

    //추가
    private Integer discountRate;
    private Integer discountedPrice;
    private boolean discountActive;

    /**
     *  할인에 따라 적용된 상품
     */
    public ItemResponseDto(Item item) {
        this.id = item.getId();
        this.name = item.getName();
        this.brand = item.getBrand();
        this.price = item.getPrice();
        this.stockQuantity = item.getStockQuantity();
        this.imageUrl = item.getImageUrl();
        this.explains = item.getExplains();

        if (item.getDiscount() != null) {
            this.discountRate = item.getDiscount().getDiscountRate();
            this.discountActive = item.getDiscount().isActive();
            this.discountedPrice = item.getEffectivePrice();
        } else {
            this.discountRate = null;
            this.discountActive = false;
            this.discountedPrice = item.getPrice();
        }

    }


}
