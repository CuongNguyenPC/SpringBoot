package vn.springbootvietnam.buynowdotcom.service.image;

import org.springframework.web.multipart.MultipartFile;
import vn.springbootvietnam.buynowdotcom.dtos.ImageDto;
import vn.springbootvietnam.buynowdotcom.model.Image;

import java.util.List;

public interface IImageService {
    Image getImageById(Long imageId);
    void deleteImageById(Long imageId);
    void updateImage(MultipartFile file,Long imageId);
    List<ImageDto> saveImages(Long productId, List<MultipartFile> files);
}
