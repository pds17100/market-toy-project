package toyproject.market.backend.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import toyproject.market.backend.exception.NotEnoughStockException;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long id;

    private String name;
    private int price;
    private int stockQuantity;

    @OneToOne(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    @JoinColumn(name = "discount_id")
    private Discount discount;

    private String imageUrl;

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemCategory> itemCategories = new ArrayList<>();


    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void addCategory(Category category) {
        ItemCategory itemCategory = new ItemCategory(this, category);
        this.itemCategories.add(itemCategory);
        category.getItemCategories().add(itemCategory);
    }

    /**
     *  Item 등록 생성자 (이미지 X)
     */
    public Item(String name, int price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }


    /**
     *  이미지 등록 기능 추가
     */
    public Item(String name, int price, int stockQuantity, String imageUrl) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.imageUrl = imageUrl;
    }

    /**
     * Item 수정 메서드
     */
    public void updateItem(String name, int price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }


    /**
     *  item 수정 이미지 추가
     */
/*    public void updateItem(String name, int price, int stockQuantity, String imageUrl) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.imageUrl = imageUrl;
    }*/


    /**
     * stock 증가
     */
    public void addStock(int quantity) {
        this.stockQuantity += quantity;
    }

    /**
     * stock 감소
     */
    public void removeStock(int quantity) {
        int restStock = this.stockQuantity - quantity;
        if (restStock < 0) {
            throw new NotEnoughStockException("재고가 부족 합니다.");
        }
        this.stockQuantity = restStock;
    }

    /**
     * 할인 적용된 가격 계산
     */
/*    public int getEffectivePrice() {
        if (discount != null && discount.isActive()) {
            return discount.getDiscountedPrice();
        }
        return price;
    }*/

    public int getEffectivePrice() {
        if (discount != null && discount.isActive()) {
            return discount.getDiscountedPrice(price);
        }
        return price;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
        if (discount.getItem() != this) {
            discount.setItem(this);
        }
    }
}
