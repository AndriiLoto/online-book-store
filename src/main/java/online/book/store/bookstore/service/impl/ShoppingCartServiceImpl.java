package online.book.store.bookstore.service.impl;

import lombok.RequiredArgsConstructor;
import online.book.store.bookstore.dto.cartitem.CreateCartItemRequestDto;
import online.book.store.bookstore.dto.cartitem.UpdateCartItemRequestDto;
import online.book.store.bookstore.dto.shoppingcart.ShoppingCartDto;
import online.book.store.bookstore.exception.EntityNotFoundException;
import online.book.store.bookstore.mapper.ShoppingCartMapper;
import online.book.store.bookstore.model.Book;
import online.book.store.bookstore.model.CartItem;
import online.book.store.bookstore.model.ShoppingCart;
import online.book.store.bookstore.model.User;
import online.book.store.bookstore.repository.book.BookRepository;
import online.book.store.bookstore.repository.cartitem.CartItemRepository;
import online.book.store.bookstore.repository.shoppingcart.ShoppingCartRepository;
import online.book.store.bookstore.service.ShoppingCartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ShoppingCartServiceImpl implements ShoppingCartService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final ShoppingCartMapper shoppingCartMapper;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;

    @Override
    @Transactional
    public ShoppingCartDto getShoppingCart(User user) {
        Long userId = user.getId();
        ShoppingCart shoppingCart = shoppingCartRepository.getShoppingCartByUserId(userId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Shopping cart not found for user: " + userId)
        );
        return shoppingCartMapper.toShoppingCartDto(shoppingCart);
    }

    @Override
    @Transactional
    public ShoppingCartDto addCartItem(User user, CreateCartItemRequestDto requestDto) {
        ShoppingCart shoppingCart = shoppingCartRepository.getShoppingCartByUserId(user.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Shopping cart not found for user: "
                                + user.getId())
        );
        Book book = bookRepository.findById(requestDto.getBookId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Book not found with id: "
                                + requestDto.getBookId())
        );
        CartItem cartItem = cartItemRepository.findByShoppingCartIdAndBookId(shoppingCart.getId(),
                book.getId()).orElseGet(
                    () -> {
                        CartItem newCartItem = new CartItem();
                        newCartItem.setShoppingCart(shoppingCart);
                        newCartItem.setBook(book);
                        newCartItem.setQuantity(0);
                        return newCartItem;
                    }
        );
        cartItem.setQuantity(cartItem.getQuantity() + requestDto.getQuantity());
        cartItemRepository.save(cartItem);

        return shoppingCartMapper.toShoppingCartDto(shoppingCart);
    }

    @Override
    @Transactional
    public ShoppingCartDto updateCartItem(User user,
                                          Long cartItemId,
                                          UpdateCartItemRequestDto requestDto) {
        CartItem cartItem = cartItemRepository
                .findByIdAndShoppingCartUserId(cartItemId,user.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Cart item not found for user: "
                                + user.getId())
        );
        cartItem.setQuantity(requestDto.getQuantity());
        cartItemRepository.save(cartItem);
        ShoppingCart shoppingCart = shoppingCartRepository.getShoppingCartByUserId(user.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Shopping cart not found for user: "
                        + user.getId())
        );
        return shoppingCartMapper.toShoppingCartDto(shoppingCart);
    }

    @Override
    @Transactional
    public void deleteCartItem(User user, Long cartItemId) {
        CartItem cartItem = cartItemRepository
                .findByIdAndShoppingCartUserId(cartItemId, user.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Cart item not found for user: "
                                + user.getId())
        );
        cartItemRepository.delete(cartItem);
    }

    @Override
    public void addUserToCart(User user) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setUser(user);
        shoppingCartRepository.save(shoppingCart);
    }
}
