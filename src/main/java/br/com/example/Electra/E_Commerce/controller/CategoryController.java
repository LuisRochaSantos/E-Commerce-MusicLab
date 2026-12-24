package br.com.example.Electra.E_Commerce.controller;

import br.com.example.Electra.E_Commerce.dto.CategoryRequest;
import br.com.example.Electra.E_Commerce.dto.CategoryResponse;
import br.com.example.Electra.E_Commerce.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//diz ao Spring que essa controller que devolve dados JSON
@RestController
//Define a rota base. Todos os endpoints dessa classe vão começar com /categories
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponse create(@Valid @RequestBody CategoryRequest request){
        return categoryService.create(request);
    }

    @GetMapping
    public List<CategoryResponse> findAll(){
        return categoryService.findAll();
    }

    @GetMapping("/{id}")
    public CategoryResponse findByID(@PathVariable Long id){
        return categoryService.findByID(id);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable Long id,@Valid @RequestBody CategoryRequest request){
        return categoryService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        categoryService.delete(id);
    }
}
