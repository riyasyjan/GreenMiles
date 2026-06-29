package greenmiles.order.service;

import greenmiles.order.entity.Order;
import greenmiles.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;

import greenmiles.cart.entity.Cart;
import greenmiles.cart.repository.CartRepository;
import greenmiles.user.entity.User;
import greenmiles.user.service.UserService;
import java.util.ArrayList;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import greenmiles.enums.DeliveryType;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order saveOrder(Order order) {
        order.setStatus("PENDING");
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrder(Long id, Order updatedOrder) {

        Order order = getOrderById(id);

        order.setUser(updatedOrder.getUser());
        order.setProduct(updatedOrder.getProduct());
        order.setQuantity(updatedOrder.getQuantity());
        order.setTotalPrice(updatedOrder.getTotalPrice());
        order.setStatus(updatedOrder.getStatus());

        return orderRepository.save(order);
    }

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public List<Order> checkout(Long userId,
                                DeliveryType deliveryType,
                                Integer redeemPoints) {

        User user = userService.getUserById(userId);

        if (redeemPoints == null) {
            redeemPoints = 0;
        }

        Integer currentPoints = user.getGreenPoints();

        if (currentPoints == null) {
            currentPoints = 0;
        }

        if (redeemPoints > currentPoints) {
            throw new RuntimeException("Not enough Green Points");
        }

        List<Cart> cartItems = cartRepository.findByUser(user);

        List<Order> orders = new ArrayList<>();
        int earnedPoints = switch (deliveryType) {

            case EXPRESS -> 0;

            case STANDARD -> 10;

            case EV -> 15;

            case BICYCLE -> 20;

        };

        for (Cart cart : cartItems) {

            Order order = new Order();

            order.setUser(user);
            order.setProduct(cart.getProduct());
            order.setQuantity(cart.getQuantity());
            double total = cart.getTotalPrice();

            if (redeemPoints > 0) {
                total = total - redeemPoints;

                if (total < 0) {
                    total = 0;
                }
            }

            order.setTotalPrice(total);
            order.setStatus("PENDING");
            order.setDeliveryType(deliveryType);
            order.setEarnedPoints(earnedPoints);

            orders.add(orderRepository.save(order));
        }

        user.setGreenPoints(currentPoints - redeemPoints + earnedPoints);

        userService.updateGreenPoints(user);



        user.setGreenPoints(currentPoints - redeemPoints + earnedPoints);

        userService.updateGreenPoints(user);

        cartRepository.deleteByUser(user);

        return orders;
    }

    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}