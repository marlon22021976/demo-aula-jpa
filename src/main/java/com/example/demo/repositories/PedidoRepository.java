package com.example.demo.repositories;

import com.example.demo.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
    // Método customizado exigido na atividade
    List<Pedido> findByCliente_Id(Long id);
}