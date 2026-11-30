package ma.majrisalma.order_service.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class OrderLineData {
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}