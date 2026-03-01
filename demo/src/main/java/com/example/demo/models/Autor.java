package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Objects;

@Entity
@Table(name = Autor.TABLE_NAME)
public class Autor {

    public static final String TABLE_NAME = "autores";

    public interface CreateAutor {}
    public interface UpdateAutor {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "nome", length = 100, nullable = false)
    @NotNull(groups = CreateAutor.class)
    @NotEmpty(groups = CreateAutor.class)
    @Size(groups = CreateAutor.class, min = 2, max = 100)
    private String nome;

    @Column(name = "email", length = 150, nullable = false, unique = true)
    @NotNull(groups = CreateAutor.class)
    @NotEmpty(groups = CreateAutor.class)
    @Email(groups = {CreateAutor.class, UpdateAutor.class})
    @Size(groups = CreateAutor.class, min = 5, max = 150)
    private String email;

    public Autor() {
    }

    public Autor(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Autor autor = (Autor) o;
        return Objects.equals(id, autor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}