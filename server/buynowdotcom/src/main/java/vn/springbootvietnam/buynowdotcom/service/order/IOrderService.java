package vn.springbootvietnam.buynowdotcom.service.order;

import vn.springbootvietnam.buynowdotcom.dtos.OrderDto;
import vn.springbootvietnam.buynowdotcom.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);
}
