package com.pedroresendev.biblioteca.repository;

import com.pedroresendev.biblioteca.data.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
