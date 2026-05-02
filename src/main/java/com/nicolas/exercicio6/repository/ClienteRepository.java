package com.nicolas.exercicio6.repository;

import com.nicolas.exercicio6.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
