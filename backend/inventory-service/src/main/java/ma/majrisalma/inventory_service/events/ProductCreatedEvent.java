package ma.majrisalma.inventory_service.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.majrisalma.inventory_service.enums.ProductState;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductCreatedEvent {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductState state;
    private String categoryId;
}