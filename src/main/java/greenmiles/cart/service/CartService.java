package greenmiles.cart.service;

import greenmiles.cart.entity.Cart;
import greenmiles.cart.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import greenmiles.user.entity.User;
import greenmiles.entity.Product;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public List<Cart> getAllCartItems() {
        return cartRepository.findAll();
    }

    public Cart getCartById(Long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
    }

    public Cart updateCart(Long id, Cart updatedCart) {

        Cart cart = getCartById(id);

        cart.setUser(updatedCart.getUser());
        cart.setProduct(updatedCart.getProduct());
        cart.setQuantity(updatedCart.getQuantity());
        cart.setTotalPrice(updatedCart.getTotalPrice());

        return cartRepository.save(cart);
    }

    public List<Cart> getCartByUser(User user) {
        return cartRepository.findByUser(user);
    }

    public void deleteCart(Long id) {
        cartRepository.deleteById(id);
    }
}