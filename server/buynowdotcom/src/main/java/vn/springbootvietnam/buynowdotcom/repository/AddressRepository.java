package vn.springbootvietnam.buynowdotcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.springbootvietnam.buynowdotcom.model.Address;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address,Long> {

    List<Address> findByUserId(Long userId);
}
