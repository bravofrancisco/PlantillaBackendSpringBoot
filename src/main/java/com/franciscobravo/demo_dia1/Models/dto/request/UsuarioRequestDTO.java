package com.franciscobravo.demo_dia1.Models.dto.request;

import jakarta.persistence.Column;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioRequestDTO {

    @NotBlank(message = "el username debe ser requerido")
    @Size(min = 5, max = 100, message = "debe tener entre 5 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String username;

    @NotBlank(message = "el password debe ser requerido")
    @Size(min = 5, max = 100, message = "debe tener entre 5 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String password;  //este dato lo vamos a ocultar

    @NotBlank(message = "el email debe ser requerido")
    @Size(min = 5, max = 100, message = "debe tener entre 5 y 100 caracteres")
    @Column(nullable = false, length = 100, unique = true)
    @Email(message = "debe ser un email válido")
    private String email;





    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
