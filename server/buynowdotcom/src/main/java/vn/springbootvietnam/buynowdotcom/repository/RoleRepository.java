package vn.springbootvietnam.buynowdotcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.springbootvietnam.buynowdotcom.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String userRole);
}
