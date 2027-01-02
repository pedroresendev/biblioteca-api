package com.pedroresendev.biblioteca.data.dto.response;

import com.pedroresendev.biblioteca.data.entity.Pessoa;

public record PessoaResponseDTO(
        Long idPessoa,
        String nome,
        String email
) {
    public PessoaResponseDTO(Pessoa pessoa){
        this(pessoa.getIdPessoa(), pessoa.getNome(), pessoa.getEmail());
    }
}
