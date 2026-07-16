package online.book.store.bookstore.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import online.book.store.bookstore.dto.order.CreateOrderRequestDto;
import online.book.store.bookstore.dto.order.OrderDto;
import online.book.store.bookstore.dto.order.UpdateOrderStatusDto;
import online.book.store.bookstore.dto.orderitem.OrderItemDto;
import online.book.store.bookstore.exception.EntityNotFoundException;
import online.book.store.bookstore.exception.OrderProcessingException;
import online.book.store.bookstore.mapper.OrderItemMapper;
import online.book.store.bookstore.mapper.OrderMapper;
import online.book.store.bookstore.model.CartItem;
import online.book.store.bookstore.model.Order;
import online.book.store.bookstore.model.OrderItem;
import online.book.store.bookstore.model.ShoppingCart;
import online.book.store.bookstore.model.Status;
import online.book.store.bookstore.model.User;
import online.book.store.bookstore.repository.order.OrderRepository;
import online.book.store.bookstore.repository.orderitem.OrderItemRepository;
import online.book.store.bookstore.repository.shoppingcart.ShoppingCartRepository;
import online.book.store.bookstore.service.OrderService;
import online.book.store.bookstore.service.ShoppingCartService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final ShoppingCartRepository shoppingCartRepository;
    private final ShoppingCartService shoppingCartService;

    @Override
    @Transactional
    public OrderDto placeOrder(User user, CreateOrderRequestDto requestDto) {
        ShoppingCart shoppingCart = shoppingCartRepository
                .getShoppingCartByUserId(user.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Shopping cart not found for user: "
                                + user.getId()));
        Set<CartItem> cartItems = shoppingCart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new OrderProcessingException("Shopping cart is empty " + shoppingCart.getId());
        }
        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(requestDto.getShippingAddress());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(Status.PENDING);
        BigDecimal totalPrice = cartItems.stream().map(
                cartItem ->
                        cartItem.getBook()
                                .getPrice()
                                .multiply(BigDecimal.valueOf(cartItem.getQuantity())))
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotal(totalPrice);
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();

            orderItem.setBook(cartItem.getBook());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getBook().getPrice());
            orderItem.setOrder(order);
            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);
        shoppingCart.getCartItems().clear();
        return orderMapper.toOrderDto(savedOrder);
    }

    @Override
    @Transactional
    public Page<OrderDto> findAllOrders(User user, Pageable pageable) {
        return orderRepository
                .findAllByUserId(user.getId(),pageable)
                .map(orderMapper::toOrderDto);
    }

    @Transactional
    @Override
    public OrderDto updateOrderStatus(Long orderId, UpdateOrderStatusDto requestDto) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(
                        () -> new EntityNotFoundException("Order not found with id: " + orderId)
                );
        order.setStatus(requestDto.getStatus());
        return orderMapper.toOrderDto(order);
    }

    @Override
    public Page<OrderItemDto> getOrderItems(User user, Long orderId, Pageable pageable) {
        return orderItemRepository.findAllByOrderIdAndOrderUserId(orderId, user.getId(), pageable)
                .map(orderItemMapper::toOrderItemDto);
    }

    @Override
    public OrderItemDto getOrderItem(User user,Long orderId, Long itemId) {
        OrderItem orderItem = orderItemRepository
                .findByOrderIdAndOrderUserIdAndId(orderId,
                        user.getId(),
                        itemId
                )
                .orElseThrow(()
                        -> new EntityNotFoundException("Order item not found with id: " + itemId));
        return orderItemMapper.toOrderItemDto(orderItem);
    }
}
