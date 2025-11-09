package com.franciscobravo.demo_dia1.Models.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
public class UsuarioEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    
    @NotBlank(message = "el username debe ser requerido")
    @Size(min = 5, max = 100, message = "debe tener entre 5 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String username;

    @NotBlank(message = "el password debe ser requerido")
    @Size(min = 5, max = 100, message = "debe tener entre 5 y 100 caracteres")
    @Column(nullable = false, length = 100)
    @JsonIgnore
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*#?&]{8,}$",
            message = "La contraseña debe tener al menos 8 caracteres, una letra y un número"
    )
    private String password;  //este dato lo vamos a ocultar

    @NotBlank(message = "el email debe ser requerido")
    @Size(min = 5, max = 100, message = "debe tener entre 5 y 100 caracteres")
    @Column(nullable = false, length = 100, unique = true)
    @Email(message = "debe ser un email válido")
    private String email;

    public UsuarioEntity() {
    }

    public UsuarioEntity(Long id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    @Override
    public String toString() {
        return "UsuarioEntity{" +
                "id=" + id +
                ", username='" + username + '\'' +
//                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
