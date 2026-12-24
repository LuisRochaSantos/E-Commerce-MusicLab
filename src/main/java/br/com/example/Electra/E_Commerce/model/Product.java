package br.com.example.Electra.E_Commerce.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

//Faz com que o JPA é uma entidade, representa uma tabela
@Entity
//define o nome da tabela
@Table(name = "Products")
public class Product {

    @Id//Marca como primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Apenas gera o id automaticamente
    private Long id;

    @Column(nullable = false)//Marca que o campo nao pode ser nulo
    private String name;

    @Column(length = 400)//Da o tamanho da coluna
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private Integer stockQuantity;

    @ManyToOne// essa seria a categoria "Muitos pra um", muitos produtos podem estar
    // em uma unica categoria
    @JoinColumn(name = "category_id", nullable = false) //no banco, isso vira uma coluna chamada category_id na tabela products que guarda o ID da categoria
    //
    private Category category;

    //Constructors
    protected Product(){}

    public Product(String name, String description, BigDecimal price,
                   String brand, Integer stockQuantity, Category category)
    {
        this.name = name;
        this.description = description;
        this.price = price;
        this.brand = brand;
        this.stockQuantity = stockQuantity;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    //Ve se dois objetos sao iguais
    public boolean equals(Object obj) {
        if (this == obj){// se forem o mesmo obejto, ok{
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Product product = (Product) obj;
        return id != null ? id.equals(product.getId()) : product.getId() == null;
    }

    @Override
    //Acelera as buscas, ele gera um numero inteiro que representa cada item e procura
    //assim de forma mais organizada
    public int hashCode(){
        return id != null ? id.hashCode() : 0;
    }

}
