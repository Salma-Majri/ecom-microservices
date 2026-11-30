package ma.majrisalma.inventory_service.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.majrisalma.inventory_service.enums.ProductState;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private int quantity;

    @Enumerated(EnumType.STRING)
    private ProductState state;

    @ManyToOne
    private Category category;
}