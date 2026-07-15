package online.book.store.bookstore.repository.orderitem;

import java.util.Optional;
import online.book.store.bookstore.model.OrderItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    Page<OrderItem> findAllByOrderIdAndOrderUserId(Long orderId, Long userId, Pageable pageable);

    Optional<OrderItem> findByOrderIdAndOrderUserIdAndId(Long orderId, Long userId, Long id);
}
