package autoreseobras.autoreseobras.business.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;


    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @ToString
    @Data
    public class AutoresDTO implements Serializable {


        private String nomeAutor;
        private char sexoAutor;
        private String email;
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        private LocalDate dataNascimento;
        private String paisOrigem;
        private String cpf;

    }

