package vn.springbootvietnam.buynowdotcom.service.product;

import vn.springbootvietnam.buynowdotcom.dtos.ProductDto;
import vn.springbootvietnam.buynowdotcom.model.Product;
import vn.springbootvietnam.buynowdotcom.request.AddProductRequest;
import vn.springbootvietnam.buynowdotcom.request.ProductUpdateRequest;

import java.util.List;

public interface IProductService {
    Product addProduct(AddProductRequest product);
    Product updateProduct(ProductUpdateRequest request, Long productId);
    Product getProductById(Long productId);

    void deleteProductById(Long productId);

    List<Product> getProductsByCategory(String category);
    List<Product> getAllProducts();
    List<Product> getProductsByCategoryAndBrand(String category, String brand);
    List<Product> getProductsByBrandAndName(String brand, String name);
    List<Product> getProductsByBrand(String brand);
    List<Product> getProductsByName(String name);

    List<Product> findDistinctProductsByName();

    List<String> getAllDistinctBrands();

    List<ProductDto> getConvertedProducts(List<Product> products);

    ProductDto convertToDto(Product product);

    List<Product> getProductsByCategoryId(Long categoryId);
}
