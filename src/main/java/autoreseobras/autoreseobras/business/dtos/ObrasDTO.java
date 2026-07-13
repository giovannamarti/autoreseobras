package autoreseobras.autoreseobras.business.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ObrasDTO {
    private String nome;
    private String descricao;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private String dataPublicacao;
}
