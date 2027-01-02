package com.pedroresendev.biblioteca.service;

import com.pedroresendev.biblioteca.data.dto.request.LivroRequestDTO;
import com.pedroresendev.biblioteca.data.dto.response.LivroResponseDTO;
import com.pedroresendev.biblioteca.data.entity.Livro;
import com.pedroresendev.biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public LivroResponseDTO criar(LivroRequestDTO dto) {
        Livro livro = new Livro(dto);
        livroRepository.save(livro);
        return new LivroResponseDTO(livro);
    }

    public List<LivroResponseDTO> listarTodos() {
        return livroRepository.findAll()
                .stream()
                .map(LivroResponseDTO::new)
                .toList();
    }

    public LivroResponseDTO buscarPorId(Long id) {
        Livro livro = buscarEntidadeLivroPorId(id);
        return new LivroResponseDTO(livro);
    }

    public LivroResponseDTO atualizar(Long id, LivroRequestDTO dto) {
        Livro livro = buscarEntidadeLivroPorId(id);
        livro.setNome(dto.nome());
        livro.setAutor(dto.autor());
        livro.setDataLancamento(dto.dataLancamento());
        livroRepository.save(livro);
        return new LivroResponseDTO(livro);
    }

    public void deletar(Long id) {
        Livro livro = buscarEntidadeLivroPorId(id);
        livroRepository.delete(livro);
    }

    private Livro buscarEntidadeLivroPorId(Long id){
        return livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));
    }
}
