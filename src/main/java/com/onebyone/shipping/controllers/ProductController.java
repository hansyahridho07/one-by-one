package com.onebyone.shipping.controllers;

import com.onebyone.shipping.config.appHandler.responseHandler.ResponseHandler;
import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.product.request.CreateProductDataRequest;
import com.onebyone.shipping.data.product.request.UpdateProductDataRequest;
import com.onebyone.shipping.data.product.response.GetDetailProductDataResponse;
import com.onebyone.shipping.data.product.response.GetPaginationProductDataResponses;
import com.onebyone.shipping.services.product.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/product")
public class ProductController {
    final ProductService productService;
    
    @PostMapping
    public ResponseEntity<Object> createProduct(@RequestBody @Valid CreateProductDataRequest request){
        productService.createProduct(request);
        return ResponseHandler.output(HttpStatus.CREATED.value(), HttpStatus.CREATED,
            "Successfully create product", null);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProduct(@RequestBody UpdateProductDataRequest request, @PathVariable("id") Long id){
        productService.updateProduct(request, id);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully update product", null);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable("id") Long id){
        productService.deleteProduct(id);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully delete product", null);
    }
    
    @GetMapping
    public ResponseEntity<Page<GetPaginationProductDataResponses>> getProducts(PaginationParam request){
        Page<GetPaginationProductDataResponses> products = productService.getProducts(request);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully get products", products);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GetDetailProductDataResponse> getProduct(@PathVariable("id") Long id){
        GetDetailProductDataResponse product = productService.getDetail(id);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully get detail product", product);
    }
}
