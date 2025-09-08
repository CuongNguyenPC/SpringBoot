package vn.springbootvietnam.buynowdotcom.service.address;

import vn.springbootvietnam.buynowdotcom.dtos.AddressDto;
import vn.springbootvietnam.buynowdotcom.model.Address;

import java.util.List;

public interface IAddressService {
    List<Address> createAddress(List<Address> addressList);
    List<Address> getUserAddresses(Long userId);
    Address getAddressById(Long addressId);
    void deleteAddress(Long addressId);
    Address updateAddress(Long id, Address address);


    List<AddressDto> convertToDto(List<Address> addressList);

    AddressDto convertToDto(Address address);
}
