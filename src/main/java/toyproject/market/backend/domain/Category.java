package toyproject.market.backend.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.BatchSize;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.*;

@Entity
@Getter
@NoArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long id;

    private String name;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;

    @Column(unique = true, nullable = false)
    private String code;

    @BatchSize(size = 100)
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<Category> child = new ArrayList<>();

    @BatchSize(size = 100)
    @OneToMany(mappedBy = "category")
    private List<ItemCategory> itemCategories = new ArrayList<>();


    public Category(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public void setParent(Category parent) {
        this.parent = parent;
        parent.getChild().add(this);
    }

}
