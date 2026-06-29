package greenmiles.cart.controller;

import greenmiles.cart.entity.Cart;
import greenmiles.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import greenmiles.user.entity.User;
import greenmiles.user.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return cartService.saveCart(cart);
    }

    @GetMapping
    public List<Cart> getAllCartItems() {
        return cartService.getAllCartItems();
    }

    @GetMapping("/{id}")
    public Cart getCartById(@PathVariable Long id) {
        return cartService.getCartById(id);
    }

    @PutMapping("/{id}")
    public Cart updateCart(
            @PathVariable Long id,
            @RequestBody Cart cart) {

        return cartService.updateCart(id, cart);
    }
    @GetMapping("/user/{userId}")
    public List<Cart> getCartByUser(@PathVariable Long userId) {

        User user = userService.getUserById(userId);

        return cartService.getCartByUser(user);
    }

    @DeleteMapping("/{id}")
    public String deleteCart(@PathVariable Long id) {

        cartService.deleteCart(id);

        return "Cart item deleted successfully";
    }
}