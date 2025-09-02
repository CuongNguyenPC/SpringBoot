package vn.springbootvietnam.buynowdotcom.service.cart;

import vn.springbootvietnam.buynowdotcom.dtos.CartItemDto;
import vn.springbootvietnam.buynowdotcom.model.CartItem;

public interface ICartItemService {
    CartItem addItemToCart(Long cartId, Long productId, int quantity);
    void removeItemFromCart(Long cartId, Long productId);
    void updateItemQuantity(Long cartId, Long productId, int quantity);
    CartItem getCartItem(Long cartId, Long productId);

    CartItemDto convertToDto(CartItem cartItem);
}
