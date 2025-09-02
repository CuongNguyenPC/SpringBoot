package vn.springbootvietnam.buynowdotcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.springbootvietnam.buynowdotcom.model.Category;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    Category findByName(String name);

    boolean existsByName(String name);
}
