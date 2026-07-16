package online.book.store.bookstore.dto.orderitem;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class OrderItemDto {
    private Long id;
    private Long bookId;
    private int quantity;
}
