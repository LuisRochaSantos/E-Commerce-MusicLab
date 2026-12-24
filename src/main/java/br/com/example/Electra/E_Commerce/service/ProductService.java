package br.com.example.Electra.E_Commerce.service;

import br.com.example.Electra.E_Commerce.dto.ProductRequest;
import br.com.example.Electra.E_Commerce.dto.ProductResponse;
import br.com.example.Electra.E_Commerce.model.Category;
import br.com.example.Electra.E_Commerce.model.Product;
import br.com.example.Electra.E_Commerce.repository.CategoryRepository;
import br.com.example.Electra.E_Commerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public ProductResponse create(ProductRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        Product product = new Product(request.name(),request.description(),request.price(),
                request.brand(), request.stockQuantity(), category);
        Product savedProduct = productRepository.save(product);
        return ProductResponse.fromEntity(savedProduct);
    }

    public List<ProductResponse> findAll(){
        List<Product> productList = productRepository.findAll();
        return productList.stream().map(ProductResponse::fromEntity).toList();
    }

    public ProductResponse findById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductResponse.fromEntity(product);
    }

    public ProductResponse update(ProductRequest request, Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setBrand(request.brand());
        product.setStockQuantity(request.stockQuantity());
        Product SavedData = productRepository.save(product);
        return ProductResponse.fromEntity(SavedData);
    }

    public void delete(Long id){
        Product product = productRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.deleteById(id);
    }
}
