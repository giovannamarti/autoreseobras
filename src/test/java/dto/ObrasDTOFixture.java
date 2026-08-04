package dto;


import autoreseobras.autoreseobras.business.dtos.ObrasDTO;

import java.time.LocalDate;


public class ObrasDTOFixture {
    public static ObrasDTO build(String nomeObra,

                                 String descricao,

                                 LocalDate dataPublicacao) {


        return new ObrasDTO(nomeObra, descricao, dataPublicacao);
    }
}

