package greenmiles.cart.repository;

import greenmiles.cart.entity.Cart;
import greenmiles.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByUser(User user);

    @Modifying
    @Transactional
    void deleteByUser(User user);
}