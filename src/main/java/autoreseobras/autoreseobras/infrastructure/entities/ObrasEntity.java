package autoreseobras.autoreseobras.infrastructure.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

public class ObrasEntity {
    @Enumerated(EnumType.STRING)

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "descricao")
    private LocalDate descricao;

    @Column(name = "datapublicacao", nullable = false)
    private String dataPublicacao;

    @ManyToMany(mappedBy = "obras")
    private List<AutoresEntity> autores;

}
