package com.example.demo.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Objects;

@Entity
@Table(name = Item.TABLE_NAME)
public class Item {

    public static final String TABLE_NAME = "item";

    public interface CreateItem {}
    public interface UpdateItem {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "produto", length = 100, nullable = false)
    @NotNull(groups = CreateItem.class)
    @NotEmpty(groups = CreateItem.class)
    @Size(groups = CreateItem.class, min = 2, max = 100)
    private String produto;

    @Column(name = "quantidade", nullable = false)
    @NotNull(groups = CreateItem.class)
    private Integer quantidade;

    // Relacionamento com Pedido (Gera a chave estrangeira pedido_id)
    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    @NotNull(groups = CreateItem.class)
    private Pedido pedido;

    public Item() {}

    public Item(Long id, String produto, Integer quantidade, Pedido pedido) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.pedido = pedido;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProduto() { return produto; }
    public void setProduto(String produto) { this.produto = produto; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Objects.equals(id, item.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
