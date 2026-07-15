package online.book.store.bookstore.service;

import online.book.store.bookstore.dto.order.CreateOrderRequestDto;
import online.book.store.bookstore.dto.order.OrderDto;
import online.book.store.bookstore.dto.order.UpdateOrderStatusDto;
import online.book.store.bookstore.dto.orderitem.OrderItemDto;
import online.book.store.bookstore.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderDto placeOrder(User user, CreateOrderRequestDto requestDto);

    Page<OrderDto> findAllOrders(User user, Pageable pageable);

    OrderDto updateOrderStatus(Long orderId, UpdateOrderStatusDto requestDto);

    Page<OrderItemDto> getOrderItems(User user,Long orderId, Pageable pageable);

    OrderItemDto getOrderItem(User user,Long orderId, Long itemId);
}
