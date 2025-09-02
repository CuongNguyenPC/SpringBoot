package vn.springbootvietnam.buynowdotcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.springbootvietnam.buynowdotcom.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByUserId(Long userId);
}
