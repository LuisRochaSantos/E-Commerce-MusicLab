package br.com.example.Electra.E_Commerce.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
    @NotBlank(message = "The name field is empty.")
    @Size(max = 100, message = "The name field exceeds the maximum length of 100 characters.")
    String name,

    @Size(max = 255, message = "The description field exceeds the maximum length of 255 characters.")
    String description
)
    {}
