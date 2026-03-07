package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Objects;

@Entity
@Table(name = Cliente.TABLE_NAME)
public class Cliente {

    public static final String TABLE_NAME = "cliente";

    // Interfaces para validação separada na criação e atualização
    public interface CreateCliente {}
    public interface UpdateCliente {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "nome", length = 100, nullable = false)
    @NotNull(groups = CreateCliente.class)
    @NotEmpty(groups = CreateCliente.class)
    @Size(groups = CreateCliente.class, min = 2, max = 100)
    private String nome;

    @Column(name = "email", length = 100, nullable = false, unique = true)
    @NotNull(groups = CreateCliente.class)
    @NotEmpty(groups = CreateCliente.class)
    @Size(groups = CreateCliente.class, min = 5, max = 100)
    private String email;

    // Construtor vazio (obrigatório para o JPA/Hibernate)
    public Cliente() {}

    // Construtor com parâmetros
    public Cliente(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Métodos equals() e hashCode() (comparando pelo ID)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}