package com.pedroresendev.biblioteca.repository;

import com.pedroresendev.biblioteca.data.entity.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
