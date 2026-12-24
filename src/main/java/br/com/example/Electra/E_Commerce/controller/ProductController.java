package br.com.example.Electra.E_Commerce.controller;

import br.com.example.Electra.E_Commerce.dto.ProductRequest;
import br.com.example.Electra.E_Commerce.dto.ProductResponse;
import br.com.example.Electra.E_Commerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private  ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {
        return productService.create(request);
    }

    @GetMapping
    public List<ProductResponse> findAll(@Valid @RequestBody ProductRequest request) {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public ProductResponse findById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@Valid @RequestBody ProductRequest request, @PathVariable Long id) {
        return productService.update(request,id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
