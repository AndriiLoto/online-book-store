package online.book.store.bookstore.repository.shoppingcart;

import java.util.Optional;
import online.book.store.bookstore.model.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {
    Optional<ShoppingCart> getShoppingCartByUserId(Long userId);
}
