package greenmiles.order.repository;

import greenmiles.order.entity.Order;
import greenmiles.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}