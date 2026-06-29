package greenmiles.order.controller;

import greenmiles.order.entity.Order;
import greenmiles.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import greenmiles.user.entity.User;
import greenmiles.user.service.UserService;
import greenmiles.dto.CheckoutRequest;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping
    public Order addOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PutMapping("/{id}")
    public Order updateOrder(
            @PathVariable Long id,
            @RequestBody Order order) {

        return orderService.updateOrder(id, order);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId) {

        User user = userService.getUserById(userId);

        return orderService.getOrdersByUser(user);


    }

    @PostMapping("/checkout")
    public List<Order> checkout(@RequestBody CheckoutRequest request) {

        return orderService.checkout(
                request.getUserId(),
                request.getDeliveryType(),
                request.getRedeemPoints()
        );
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return "Order deleted successfully";
    }
}