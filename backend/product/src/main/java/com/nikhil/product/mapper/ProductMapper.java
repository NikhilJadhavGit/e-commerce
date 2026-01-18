package com.nikhil.product.mapper;

import com.nikhil.product.dto.request.CreateProductRequest;
import com.nikhil.product.dto.request.UpdateProductRequest;
import com.nikhil.product.dto.response.ProductResponse;
import com.nikhil.product.dto.response.ProductSummaryResponse;
import com.nikhil.product.model.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // CREATE
    Product toEntity(CreateProductRequest request);

    // UPDATE (partial update)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(UpdateProductRequest request, @MappingTarget Product product);

    // READ (full view)
    @Mapping(source = "imageUrls", target = "images")
    ProductResponse toResponse(Product product);

    // READ (summary view)
    @Mapping(source = "imageUrls", target = "images")
    ProductSummaryResponse toSummary(Product product);
}

