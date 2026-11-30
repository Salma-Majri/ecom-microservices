package ma.majrisalma.customer_service.queries;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class GetCustomerByIdQuery {
    private String id;
}