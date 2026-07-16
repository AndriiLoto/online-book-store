package online.book.store.bookstore.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import online.book.store.bookstore.dto.order.CreateOrderRequestDto;
import online.book.store.bookstore.dto.order.OrderDto;
import online.book.store.bookstore.dto.order.UpdateOrderStatusDto;
import online.book.store.bookstore.dto.orderitem.OrderItemDto;
import online.book.store.bookstore.model.User;
import online.book.store.bookstore.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Orders", description = "Endpoints for orders")
@RequiredArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(description = "Place a new order for the authenticated user")
    public OrderDto placeOrder(@AuthenticationPrincipal User user,
                               @RequestBody @Valid CreateOrderRequestDto requestDto) {
        return orderService.placeOrder(user, requestDto);
    }

    @GetMapping
    @Operation(description = "Get all orders for the authenticated user")
    public Page<OrderDto> findAllOrders(@AuthenticationPrincipal User user, Pageable pageable) {
        return orderService.findAllOrders(user, pageable);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PatchMapping("/{orderId}")
    @Operation(description = "Update order status by an admin")
    public OrderDto updateOrderStatus(@PathVariable Long orderId,
                                      @RequestBody @Valid UpdateOrderStatusDto requestDto) {
        return orderService.updateOrderStatus(orderId, requestDto);
    }

    @GetMapping("/{orderId}/items")
    @Operation(description = "Get order items for the authenticated user")
    public Page<OrderItemDto> getOrderItems(@AuthenticationPrincipal User user,
                                            @PathVariable Long orderId,
                                            Pageable pageable) {
        return orderService.getOrderItems(user, orderId, pageable);
    }

    @GetMapping("/{orderId}/items/{itemId}")
    @Operation(description = "Get order item for the authenticated user")
    public OrderItemDto getOrderItem(@AuthenticationPrincipal User user,
                                     @PathVariable Long orderId,
                                     @PathVariable Long itemId) {
        return orderService.getOrderItem(user, orderId, itemId);
    }
}
