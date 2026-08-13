package edu.anant.service.impl;

import edu.anant.dto.request.AddressRequest;
import edu.anant.dto.response.AddressResponse;
import edu.anant.entity.Address;
import edu.anant.entity.User;
import edu.anant.exception.DuplicateResourceException;
import edu.anant.exception.ResourceNotFoundException;
import edu.anant.mapper.AddressMapper;
import edu.anant.repository.AddressRepository;
import edu.anant.security.service.CurrentUserService;
import edu.anant.service.AddressService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    private final AddressMapper addressMapper;

    private final CurrentUserService currentUserService;


    @Override
    @Transactional
    public AddressResponse addAddress(AddressRequest request) {

        User user = currentUserService.getCurrentUser();

        // User already has an address
        if (addressRepository.existsByUserId(user.getId())) {
            throw new DuplicateResourceException(
                    "Address already exists"
            );
        }

        Address address = Address.builder()
                .addressLine1(request.getAddressLine1())
                .addressLine2(request.getAddressLine2())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .postalCode(request.getPostalCode())
                .user(user)
                .build();

        address = addressRepository.save(address);

        return addressMapper.toResponse(address);
    }


    @Override
    public AddressResponse getMyAddress() {

        Long userId = currentUserService.getUserId();

        Address address = addressRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"
                        ));

        return addressMapper.toResponse(address);
    }


    @Override
    @Transactional
    public AddressResponse updateAddress(AddressRequest request) {

        Long userId = currentUserService.getUserId();

        Address address = addressRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"
                        ));

        address.setAddressLine1(request.getAddressLine1());
        address.setAddressLine2(request.getAddressLine2());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPostalCode(request.getPostalCode());

        address = addressRepository.save(address);

        return addressMapper.toResponse(address);
    }


    @Override
    @Transactional
    public void deleteAddress() {

        Long userId = currentUserService.getUserId();

        Address address = addressRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"
                        ));

        addressRepository.delete(address);
    }
}