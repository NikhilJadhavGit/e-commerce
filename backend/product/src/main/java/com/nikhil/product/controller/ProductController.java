package com.nikhil.product.controller;

import com.nikhil.product.dto.request.CreateProductRequest;
import com.nikhil.product.dto.request.UpdateProductRequest;
import com.nikhil.product.dto.response.ProductResponse;
import com.nikhil.product.dto.response.ProductSummaryResponse;
import com.nikhil.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@Valid @RequestBody CreateProductRequest request){
        return productService.createProduct(request);
    }

    @GetMapping("/{id}")
    public ProductResponse readProductById(@PathVariable Long id){
        return productService.readProductById(id);
    }

    @GetMapping
    public Page<ProductSummaryResponse> readProducts(Pageable pageable){
        return productService.readProducts(pageable);
    }

    @GetMapping("/category/{category}")
    public Page<ProductSummaryResponse> readProductsByCategory(@PathVariable String category, Pageable pageable){
        return productService.readProductsByCategory(category, pageable);
    }

    @GetMapping("/name/{name}")
    public Page<ProductSummaryResponse> readProductsByName(@PathVariable String name, Pageable pageable){
        return productService.readProductsByName(name, pageable);
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable Long id,@Valid @RequestBody UpdateProductRequest request){
        return productService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @DeleteMapping("/hard-delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void hardDeleteProduct(@PathVariable Long id){
        productService.hardDeleteProduct(id);
    }

    @PostMapping("/{id}/images")
    public ProductResponse addImage(@PathVariable Long id, String imageUrl){
        return productService.addImage(id, imageUrl);
    }

    @DeleteMapping("/{id}/images")
    public ProductResponse removeImage(@PathVariable Long id, String imageUrl){
        return productService.removeImage(id, imageUrl);
    }

}
