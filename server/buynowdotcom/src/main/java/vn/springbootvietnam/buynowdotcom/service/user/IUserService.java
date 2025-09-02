package vn.springbootvietnam.buynowdotcom.service.user;

import vn.springbootvietnam.buynowdotcom.dtos.UserDto;
import vn.springbootvietnam.buynowdotcom.model.User;
import vn.springbootvietnam.buynowdotcom.request.CreateUserRequest;
import vn.springbootvietnam.buynowdotcom.request.UserUpdateRequest;

public interface IUserService {
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    User getUserById(Long userId);
    void deleteUser(Long userId);


    UserDto convertUserToDto(User user);

    User getAuthenticatedUser();
}
