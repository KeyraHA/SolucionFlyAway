package com.example.semana7.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

@Getter
public class RequestUserDTO {

    @NotNull
    @NotEmpty
    //VALIDANDO EMAIL
    @Email
    private String email;

    @NotNull
    @NotEmpty
    //NOMBRE Y APELLIDO OCN 1 LETRA MAYUSUCLA
    @Pattern(regexp = "^[A-Z].+")
    private String nombre;

    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Z].+") //Patrones
    private String apellido;

    @NotNull
    @NotEmpty
    @Length(min = 8, message = "Mínimo 8 caracteres")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
            message = "Debe tener al menos una letra y un número"
    )
    private String contrasena;

}
