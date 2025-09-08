package vn.springbootvietnam.buynowdotcom.request;

import lombok.Data;
import vn.springbootvietnam.buynowdotcom.model.Address;

import java.util.List;

@Data
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private List<Address> addressList;

}
