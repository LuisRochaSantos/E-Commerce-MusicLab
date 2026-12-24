package br.com.example.Electra.E_Commerce.repository;

import br.com.example.Electra.E_Commerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
