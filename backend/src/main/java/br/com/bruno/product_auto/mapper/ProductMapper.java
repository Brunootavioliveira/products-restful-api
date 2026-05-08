package br.com.bruno.product_auto.mapper;

import br.com.bruno.product_auto.domain.Product;
import br.com.bruno.product_auto.dto.ProductRequestDTO;
import br.com.bruno.product_auto.dto.ProductResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(ProductRequestDTO dto);
    ProductResponseDTO toResponse(Product product);
}
