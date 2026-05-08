package br.com.bruno.product_auto.repository;

import br.com.bruno.product_auto.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
