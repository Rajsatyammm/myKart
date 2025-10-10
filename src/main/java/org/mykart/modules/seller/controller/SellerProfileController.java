package org.mykart.modules.seller.controller;

import lombok.RequiredArgsConstructor;
import org.mykart.modules.seller.dto.request.SellerRegisterDto;
import org.mykart.modules.seller.dto.response.ApiResponse;
import org.mykart.modules.seller.service.ISellerProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/seller")
@RequiredArgsConstructor
public class SellerProfileController {

    private final ISellerProfileService sellerProfileService;

    public ResponseEntity<ApiResponse> getProfile() {
        return null;
    }

    private ResponseEntity<ApiResponse> createUser(@RequestBody SellerRegisterDto registerDto) {
        return null;
    }
}
