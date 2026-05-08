package br.com.bruno.product_auto.service;

import br.com.bruno.product_auto.domain.Product;
import br.com.bruno.product_auto.dto.ProductRequestDTO;
import br.com.bruno.product_auto.dto.ProductResponseDTO;
import br.com.bruno.product_auto.exception.ResourceNotFoundException;
import br.com.bruno.product_auto.mapper.ProductMapper;
import br.com.bruno.product_auto.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        Product saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado!"));

        return productMapper.toResponse(product);
    }

    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> findAll(Pageable pageable) {

        if (pageable.getPageSize() > 10) {
            throw new IllegalArgumentException(
                    "Maximo de 10 itens por página"
            );
        }

        Page<Product> products = productRepository.findAll(pageable);

        return products.map(productMapper::toResponse);
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO productDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado!"));

        product.setName(productDTO.name());
        product.setPrice(productDTO.price());
        product.setDescription(productDTO.description());

        Product productUpdate = productRepository.save(product);

        return productMapper.toResponse(productUpdate);
    }

    @Transactional
    public ProductResponseDTO partialUpdate(Long id, ProductRequestDTO productDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado!"));

        product.setPrice(productDTO.price());

        Product priceUpdate = productRepository.save(product);

        return productMapper.toResponse(priceUpdate);
    }


    @Transactional
    public void delete(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado!"));

        productRepository.delete(product);
    }


}
