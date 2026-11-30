package ma.majrisalma.order_service.projections;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.order_service.dtos.OrderLineData;
import ma.majrisalma.order_service.dtos.OrderResponse;
import ma.majrisalma.order_service.entities.Order;
import ma.majrisalma.order_service.entities.OrderLine;
import ma.majrisalma.order_service.events.OrderCreatedEvent;
import ma.majrisalma.order_service.events.OrderStatusChangedEvent;
import ma.majrisalma.order_service.queries.GetAllOrdersQuery;
import ma.majrisalma.order_service.queries.GetOrderByIdQuery;
import ma.majrisalma.order_service.queries.GetOrdersByCustomerQuery;
import ma.majrisalma.order_service.repositories.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderProjection {

    private final OrderRepository orderRepository;

    // ===== Event handlers =====

    @EventHandler
    public void on(OrderCreatedEvent event) {
        Order order = Order.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .orderDate(event.getOrderDate())
                .deliveryDate(event.getDeliveryDate())
                .deliveryAddress(event.getDeliveryAddress())
                .status(event.getStatus())
                .build();

        for (OrderLineData data : event.getLines()) {
            order.getLines().add(OrderLine.builder()
                    .productId(data.getProductId())
                    .quantity(data.getQuantity())
                    .unitPrice(data.getUnitPrice())
                    .discount(data.getDiscount())
                    .order(order)
                    .build());
        }
        orderRepository.save(order);
    }

    @EventHandler
    public void on(OrderStatusChangedEvent event) {
        orderRepository.findById(event.getId()).ifPresent(order -> {
            order.setStatus(event.getStatus());
            orderRepository.save(order);
        });
    }

    // ===== Query handlers =====

    @QueryHandler
    public List<OrderResponse> handle(GetAllOrdersQuery query) {
        return orderRepository.findAll().stream().map(this::toResponse).toList();
    }

    @QueryHandler
    public OrderResponse handle(GetOrderByIdQuery query) {
        return orderRepository.findById(query.getId())
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Commande introuvable : " + query.getId()));
    }

    @QueryHandler
    public List<OrderResponse> handle(GetOrdersByCustomerQuery query) {
        return orderRepository.findByCustomerId(query.getCustomerId())
                .stream().map(this::toResponse).toList();
    }

    private OrderResponse toResponse(Order order) {
        List<OrderLineData> lines = order.getLines().stream()
                .map(l -> new OrderLineData(l.getProductId(), l.getQuantity(), l.getUnitPrice(), l.getDiscount()))
                .toList();
        double total = order.getLines().stream().mapToDouble(OrderLine::getAmount).sum();

        return new OrderResponse(order.getId(), order.getCustomerId(), order.getOrderDate(),
                order.getDeliveryDate(), order.getDeliveryAddress(), order.getStatus(),
                total, new java.util.ArrayList<>(lines));
    }
}