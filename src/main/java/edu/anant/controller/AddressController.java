package edu.anant.controller;

import edu.anant.dto.request.AddressRequest;
import edu.anant.dto.response.AddressResponse;
import edu.anant.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CUSTOMER')")
    public AddressResponse addAddress(
            @Valid @RequestBody AddressRequest request
    ) {
        return addressService.addAddress(request);
    }



    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public AddressResponse getMyAddress() {

        return addressService.getMyAddress();
    }


    @PutMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public AddressResponse updateAddress(
            @Valid @RequestBody AddressRequest request
    ) {
        return addressService.updateAddress(request);
    }




    @DeleteMapping("/me")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('CUSTOMER')")
    public void deleteAddress() {

        addressService.deleteAddress();
    }
}