package dto;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;


import java.time.LocalDate;


public class AutoresDTOFixture {
    public static AutoresDTO build(
            String nomeAutor,
            char sexoAutor,
            String email,
            LocalDate dataNascimento,
            String paisOrigem,
            String cpf){

        return new AutoresDTO(nomeAutor, sexoAutor, email, dataNascimento, paisOrigem, cpf);
    }
}
