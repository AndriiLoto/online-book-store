package online.book.store.bookstore.dto.order;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import online.book.store.bookstore.model.Status;

@Getter
@Setter
@ToString
public class UpdateOrderStatusDto {
    @NotBlank
    private Status status;
}
