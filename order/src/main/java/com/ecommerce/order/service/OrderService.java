package com.ecommerce.order.service;

import com.ecommerce.order.dto.OrderItemDTO;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.model.*;
import com.ecommerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CartService cartService;

    public Optional<OrderResponse> createOrder(String userId) {
        //Validate cart items then validate user
        List<CartItem> cartItems = cartService.getCartItems(Long.valueOf(userId));
        if (cartItems.isEmpty()) {
            return Optional.empty();
        }
/*        Optional<User> userOptional = userRepository.findById(Long.valueOf(userId));
        if (userOptional.isEmpty()) {
            return Optional.empty();
        }
        User user = userOptional.get();*/
        //calculate total price
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        //reduce is used to combine all the values in the stream, initial value is 0 the starting point and then it starts adding
        //create order
        Orders orders = new Orders();
        orders.setUserId(Long.valueOf(userId));
        orders.setStatus(OrderStatus.CONFIRMED);
        orders.setTotalAmount(totalPrice);

        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> new OrderItem(
                        null,
                        item.getProductId(),
                        item.getQuantity(),
                        item.getPrice(),
                        orders
                )).collect(Collectors.toList());
        orders.setItems(orderItems);
        Orders savedOrder = orderRepository.save(orders);
        //claer the cart ince order is place
        cartService.clearCart(userId);

        return Optional.of(mapToOrderResponse(savedOrder));
    }
//Cart item table stores totalprice (quantity * price)
    private OrderResponse mapToOrderResponse(Orders order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getItems().stream()
                        .map(orderItem -> new OrderItemDTO(
                                orderItem.getId(),
                                orderItem.getProductId(),
                                orderItem.getQuantity(),
                                orderItem.getPrice(),
                                orderItem.getPrice().multiply(new BigDecimal(orderItem.getQuantity()))
                        )).collect(Collectors.toList()),
                order.getCreatedAt()
        );
    }
}
