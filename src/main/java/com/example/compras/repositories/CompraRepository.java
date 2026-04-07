package com.example.compras.repositories;

import com.example.compras.models.CompraModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompraRepository extends JpaRepository<CompraModel, Long> {
}
