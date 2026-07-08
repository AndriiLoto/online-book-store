package online.book.store.bookstore.dto.shoppingcart;

import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import online.book.store.bookstore.dto.cartitem.CartItemDto;

@Getter
@Setter
@ToString
public class ShoppingCartDto {
    private Long id;
    private Long userId;
    private Set<CartItemDto> cartItems;
}
