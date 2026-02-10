package com.nikhil.product.service;

import com.nikhil.product.dto.request.CreateProductRequest;
import com.nikhil.product.dto.request.UpdateProductRequest;
import com.nikhil.product.dto.response.ProductResponse;
import com.nikhil.product.dto.response.ProductSummaryResponse;
import com.nikhil.product.exception.NotFoundException;
import com.nikhil.product.mapper.ProductMapper;
import com.nikhil.product.model.Product;
import com.nikhil.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    //createProduct
    public ProductResponse createProduct(CreateProductRequest request) {
        System.out.println("hello");
        Product product = productMapper.toEntity(request);
        productRepository.save(product);
        return productMapper.toResponse(product);
    }

    //readById
    @Transactional(readOnly = true)
    public ProductResponse readProductById(Long id) {
        Product product = getActiveProductById(id);
        return productMapper.toResponse(product);
    }
    //readWithPagination
    @Transactional(readOnly = true)
    public Page<ProductSummaryResponse> readProducts(Pageable pageable) {
        return productRepository
                .findAllByDeletedFalse(pageable)
                .map(productMapper::toSummary);
    }
    @Transactional(readOnly = true)
    public Page<ProductSummaryResponse> readProductsByCategory(String category, Pageable pageable) {
        return productRepository
                .findByCategoryAndDeletedFalse(category, pageable)
                .map(productMapper::toSummary);
    }
    @Transactional(readOnly = true)
    public Page<ProductSummaryResponse> readProductsByName(String name, Pageable pageable) {
        return productRepository
                .findByDeletedFalseAndNameContaining(name, pageable)
                .map(productMapper::toSummary);
    }

    //updateProduct
    public ProductResponse updateProduct(Long id,UpdateProductRequest request){
        Product product = getActiveProductById(id);
        productMapper.updateEntity(request,product);
        return productMapper.toResponse(product);
    }

    //soft delete
    public void deleteProduct(Long id){
        Product product = getActiveProductById(id);
        product.setDeleted(true);
    }

    //hard delete
    public void hardDeleteProduct(Long id){
        Product product = getActiveProductById(id);
        productRepository.delete(product);
    }

    //add image
    public ProductResponse addImage(Long id, String imageUrl){
        Product product = getActiveProductById(id);
        product.getImageUrls().add(imageUrl);
        return productMapper.toResponse(product);
    }

    //remove image
    public ProductResponse removeImage(Long id, String imageUrl){
        Product product = getActiveProductById(id);
        product.getImageUrls().remove(imageUrl);
        return productMapper.toResponse(product);
    }

    //utility
    public Product getActiveProductById(Long id){
        return productRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));
    }

}
