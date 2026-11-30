package ma.majrisalma.inventory_service.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.majrisalma.inventory_service.enums.ProductState;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductQuantityUpdatedEvent {
    private String id;
    private int quantity;
    private ProductState state;
}