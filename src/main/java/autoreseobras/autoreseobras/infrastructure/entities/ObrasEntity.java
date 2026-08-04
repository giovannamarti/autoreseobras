package autoreseobras.autoreseobras.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Data
@Table(name = "OBRAS")
public class ObrasEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nomeObra;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "dataPublicacao", nullable = false)
    private LocalDate dataPublicacao;

    @ManyToMany(mappedBy = "obras")
    private List<AutoresEntity> autores;

}
