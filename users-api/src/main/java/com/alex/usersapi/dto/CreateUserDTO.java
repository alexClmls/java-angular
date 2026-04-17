package com.alex.usersapi.dto;

import jakarta.validation.constraints.*;

public class CreateUserDTO {

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 50, message = "Le prénom doit contenir entre 2 et 50 caractères")
    private String prenom;

    @Min(value = 0, message = "L'âge doit être positif")
    @Max(value = 150, message = "L'âge ne peut pas dépasser 150")
    private int age;

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}