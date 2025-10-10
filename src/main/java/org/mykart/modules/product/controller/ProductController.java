package org.mykart.modules.product.controller;

import lombok.RequiredArgsConstructor;
import org.mykart.modules.product.dto.request.CreateProductDto;
import org.mykart.modules.product.dto.response.ApiResponse;
import org.mykart.modules.product.service.IProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;

    public ResponseEntity<ApiResponse> addProduct(@RequestBody CreateProductDto productDto) {
        return null;
    }
}
