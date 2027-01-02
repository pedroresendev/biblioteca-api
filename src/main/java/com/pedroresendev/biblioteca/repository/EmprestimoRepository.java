package com.pedroresendev.biblioteca.repository;

import com.pedroresendev.biblioteca.data.entity.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
