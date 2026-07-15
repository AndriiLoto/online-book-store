package online.book.store.bookstore.dto.order;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CreateOrderRequestDto {
    @NotBlank
    private String shippingAddress;
}
