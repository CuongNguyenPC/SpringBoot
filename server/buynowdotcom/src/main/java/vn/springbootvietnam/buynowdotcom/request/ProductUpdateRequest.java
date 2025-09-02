package vn.springbootvietnam.buynowdotcom.request;

import lombok.Data;
import vn.springbootvietnam.buynowdotcom.model.Category;

import java.math.BigDecimal;
@Data
public class ProductUpdateRequest {
    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String description;
    private Category category;
}
