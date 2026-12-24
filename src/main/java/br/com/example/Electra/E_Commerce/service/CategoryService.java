package br.com.example.Electra.E_Commerce.service;

import br.com.example.Electra.E_Commerce.dto.CategoryRequest;
import br.com.example.Electra.E_Commerce.dto.CategoryResponse;
import br.com.example.Electra.E_Commerce.model.Category;
import br.com.example.Electra.E_Commerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//Notação de que isso é um serviço
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    //Construtor do repositorio
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    //Cadastra novas categorias
    public CategoryResponse create(CategoryRequest request){
        //Registra a nova categoria
        Category category = new Category(request.name(), request.description());
        //Salva no Banco
        Category savedCategory = categoryRepository.save(category);
        //Converte e retorna o valor
        return CategoryResponse.fromEntity(savedCategory);
    }
    //Lista os dados
    public List<CategoryResponse> findAll(){
        //Criar um objeto
        List<Category> categories = categoryRepository.findAll();
        //primeiro transforma a lista num fluxo de elementos
        return categories.stream()
                //aplica um from entity em cada categoria e converte pro valor de CategoryReponse
                .map(CategoryResponse::fromEntity)
                //Retorna o resultado
                .toList();
    }
    //Devolve um Optional(Optional é um container que pode ou não ter um valor dentro.
    // Isso existe porque a categoria pode não existir no banco, e ao invés de devolver null o Java usa
    // Optional para forçar você a tratar esse caso.)
    public CategoryResponse findByID(Long id){
        //Procura a Categoria pelo banco, se der certo continua, se não retorna um erro
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return CategoryResponse.fromEntity(category);

    }
    //Atualiza dados, voce procura por dados e altera eles
    public CategoryResponse update(Long id, CategoryRequest request){
        //Procura o Id, Se der erro ele para aqui
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        //Adiciona o nome e a descricao do dado que foi alterado
        category.setName(request.name());
        category.setDescription(request.description());
        //Salva o dado e retorna
        Category updateCategory = categoryRepository.save(category);
        return CategoryResponse.fromEntity(updateCategory);
    }

    //Deleta dados
    public void delete(Long id){
        //Procura pelo Id, se der erro ele para por aqui
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        //Deleta o dado se encontrado
        categoryRepository.deleteById(category.getId());
    }
}
