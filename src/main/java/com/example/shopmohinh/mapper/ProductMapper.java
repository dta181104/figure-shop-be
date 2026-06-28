package com.example.shopmohinh.mapper;

import com.example.shopmohinh.dto.projection.ProductProjection;
import com.example.shopmohinh.dto.request.ProductRequest;
import com.example.shopmohinh.dto.response.ProductResponse;
import com.example.shopmohinh.entity.Product;
import org.mapstruct.*;

//báo cho Maptruct bt class này để sd trong spring
@Mapper(componentModel = "spring")
public interface ProductMapper {
//    @Mapping(target = "permissions",ignore = true)
    Product toProduct(ProductRequest request);

    @Mapping(target = "categoryId", source = "category.id")
    ProductResponse toProductResponse(Product request);

    ProductResponse toProductResponse(ProductProjection projection);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProduct(@MappingTarget Product product, ProductRequest request);
}
