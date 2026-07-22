package autoreseobras.autoreseobras.business.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @ToString
    @Data
    public class AutoresDTO implements Serializable {


        private String nomeAutor;
        private String sexoAutor;
        private String email;
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        private String dataNascimento;
        private String paisOrigem;
        private String cpf;

    }

