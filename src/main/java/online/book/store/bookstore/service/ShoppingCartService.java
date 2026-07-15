package online.book.store.bookstore.service;

import online.book.store.bookstore.dto.cartitem.CreateCartItemRequestDto;
import online.book.store.bookstore.dto.cartitem.UpdateCartItemRequestDto;
import online.book.store.bookstore.dto.shoppingcart.ShoppingCartDto;
import online.book.store.bookstore.model.User;

public interface ShoppingCartService {

    ShoppingCartDto getShoppingCart(User user);

    ShoppingCartDto addCartItem(User user, CreateCartItemRequestDto requestDto);

    ShoppingCartDto updateCartItem(User user, Long cartItemId, UpdateCartItemRequestDto requestDto);

    void addUserToCart(User user);

    void deleteCartItem(User user, Long cartItemId);
}
