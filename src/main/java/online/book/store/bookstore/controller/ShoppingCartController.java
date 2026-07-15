package online.book.store.bookstore.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import online.book.store.bookstore.dto.cartitem.CreateCartItemRequestDto;
import online.book.store.bookstore.dto.cartitem.UpdateCartItemRequestDto;
import online.book.store.bookstore.dto.shoppingcart.ShoppingCartDto;
import online.book.store.bookstore.model.User;
import online.book.store.bookstore.service.ShoppingCartService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Shopping Cart", description = "Endpoints for shopping cart")
@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;

    @GetMapping
    @Operation(summary = "Get shopping cart",
            description = "Get shopping cart for the authenticated user")
    public ShoppingCartDto getShoppingCart(@AuthenticationPrincipal User user) {
        return shoppingCartService.getShoppingCart(user);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add item to shopping cart",
            description = "Add item to shopping cart for the authenticated user")
    public ShoppingCartDto addCartItem(@AuthenticationPrincipal User user,
                                       @RequestBody @Valid CreateCartItemRequestDto requestDto) {
        return shoppingCartService.addCartItem(user, requestDto);
    }

    @PutMapping("/items/{cartItemId}")
    @Operation(summary = "Update shopping cart item",
            description = "Update shopping cart item for the authenticated user")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ShoppingCartDto updateCartItem(@AuthenticationPrincipal User user,
                                          @PathVariable Long cartItemId,
                                          @RequestBody @Valid UpdateCartItemRequestDto requestDto) {
        return shoppingCartService.updateCartItem(user, cartItemId, requestDto);
    }

    @DeleteMapping("/items/{cartItemId}")
    @Operation(summary = "Delete shopping cart item",
            description = "Delete shopping cart item for the authenticated user")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCartItem(@AuthenticationPrincipal User user, @PathVariable Long cartItemId) {
        shoppingCartService.deleteCartItem(user, cartItemId);
    }
}
