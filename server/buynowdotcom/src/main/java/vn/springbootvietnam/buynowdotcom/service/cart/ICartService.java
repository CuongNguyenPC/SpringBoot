package vn.springbootvietnam.buynowdotcom.service.cart;

import vn.springbootvietnam.buynowdotcom.dtos.CartDto;
import vn.springbootvietnam.buynowdotcom.model.Cart;
import vn.springbootvietnam.buynowdotcom.model.User;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long cartId);
    Cart getCartByUserId(Long userId);
    void clearCart(Long cartId);
    Cart initializeNewCartForUser(User user);
    BigDecimal getTotalPrice (Long cartId);

    CartDto convertToDto(Cart cart);
}
