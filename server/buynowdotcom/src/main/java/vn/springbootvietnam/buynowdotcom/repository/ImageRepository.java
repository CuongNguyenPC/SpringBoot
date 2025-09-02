package vn.springbootvietnam.buynowdotcom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.springbootvietnam.buynowdotcom.model.Image;

import java.util.List;

public interface ImageRepository extends JpaRepository<Image,Long> {
    List<Image> findByProductId(Long id);
}
