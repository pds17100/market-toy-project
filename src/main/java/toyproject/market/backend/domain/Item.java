package toyproject.market.backend.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import toyproject.market.backend.exception.NotEnoughStockException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@EntityListeners(AuditingEntityListener.class)
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long id;

    private String name;
    private String brand;
    private int price;
    private int stockQuantity;

    @OneToOne(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Discount discount;

    private String imageUrl;

    @Column(length = 1000)
    private String explains;

    @CreatedDate
    @Column(updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime createdDate;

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
    public Item(String name, String brand, int price, int stockQuantity) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * Item 등록 생성자 (상품 상세 설명 추가)
     */
    public Item(String name, String brand, int price, int stockQuantity, String explains) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.explains = explains;
    }


    /**
     *  이미지 등록 기능 추가
     */
/*    public Item(String name, int price, int stockQuantity, String imageUrl) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.imageUrl = imageUrl;
    }*/

    /**
     *  상품 설명 필드 추가
     */
/*    public Item(String name, int price, int stockQuantity, String imageUrl, String explain) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.imageUrl = imageUrl;
        this.explain = explain;
    }*/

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
