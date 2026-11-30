package ma.majrisalma.order_service.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;

    @ManyToOne
    private Order order;

    public double getAmount() {
        return quantity * unitPrice * (1 - discount / 100);
    }
}