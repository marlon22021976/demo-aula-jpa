package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = Pedido.TABLE_NAME)
public class Pedido {

    public static final String TABLE_NAME = "pedido";

    public interface CreatePedido {}
    public interface UpdatePedido {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "data", nullable = false)
    @NotNull(groups = CreatePedido.class)
    private LocalDate data;

    // Relacionamento com Cliente (Gera a chave estrangeira cliente_id)
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    @NotNull(groups = CreatePedido.class)
    private Cliente cliente;

    public Pedido() {}

    public Pedido(Long id, LocalDate data, Cliente cliente) {
        this.id = id;
        this.data = data;
        this.cliente = cliente;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}