package edu.anant.service;

import edu.anant.dto.request.AddressRequest;
import edu.anant.dto.response.AddressResponse;

public interface AddressService {

    AddressResponse addAddress(AddressRequest request);

    AddressResponse getMyAddress();

    AddressResponse updateAddress(AddressRequest request);

    void deleteAddress();
}