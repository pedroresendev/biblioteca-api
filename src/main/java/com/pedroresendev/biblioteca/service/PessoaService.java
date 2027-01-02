package com.pedroresendev.biblioteca.service;

import com.pedroresendev.biblioteca.data.dto.request.PessoaRequestDTO;
import com.pedroresendev.biblioteca.data.dto.response.PessoaResponseDTO;
import com.pedroresendev.biblioteca.data.entity.Pessoa;
import com.pedroresendev.biblioteca.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public PessoaResponseDTO criar(PessoaRequestDTO dto){
        Pessoa pessoa = new Pessoa(dto);
        pessoaRepository.save(pessoa);
        return new PessoaResponseDTO(pessoa);
    }

    public List<PessoaResponseDTO> listarTodos() {
        return pessoaRepository.findAll()
                .stream()
                .map(PessoaResponseDTO::new)
                .toList();
    }

    public PessoaResponseDTO buscarPorId(Long id) {
        Pessoa pessoa = buscarEntidadePessoaPorId(id);
        return new PessoaResponseDTO(pessoa);
    }

    public PessoaResponseDTO atualizar(Long id, PessoaRequestDTO dto){
        Pessoa pessoa = buscarEntidadePessoaPorId(id);
        pessoa.setNome(dto.nome());
        pessoa.setCpf(dto.cpf());
        pessoa.setCep(dto.cep());
        pessoa.setEmail(dto.email());
        pessoaRepository.save(pessoa);
        return new PessoaResponseDTO(pessoa);
    }

    public void deletar(Long id) {
        Pessoa pessoa = buscarEntidadePessoaPorId(id);
        pessoaRepository.delete(pessoa);
    }


    private Pessoa buscarEntidadePessoaPorId(Long id){
        return pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

}
