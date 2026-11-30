package ma.majrisalma.order_service.queries;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class GetOrdersByCustomerQuery {
    private String customerId;
}