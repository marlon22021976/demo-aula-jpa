package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Objects;

@Entity
@Table(name = Categoria.TABLE_NAME)
public class Categoria {

    public static final String TABLE_NAME = "categorias";

    public interface CreateCategoria {}
    public interface UpdateCategoria {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "nome", length = 50, nullable = false, unique = true)
    @NotNull(groups = CreateCategoria.class)
    @NotEmpty(groups = CreateCategoria.class)
    @Size(groups = CreateCategoria.class, min = 2, max = 50)
    private String nome;

    @Column(name = "descricao", length = 255, nullable = false)
    @NotNull(groups = CreateCategoria.class)
    @NotEmpty(groups = CreateCategoria.class)
    @Size(groups = CreateCategoria.class, min = 5, max = 255)
    private String descricao;

    public Categoria() {
    }

    public Categoria(Long id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return Objects.equals(id, categoria.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}