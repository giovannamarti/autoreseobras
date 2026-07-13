package autoreseobras.autoreseobras.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @ToString
    @Builder
    @Entity
    @Data
    @Table(name = "AUTORES")
    public class AutoresEntity implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "nome", nullable = false)
        private String nomeAutor;

        public enum Sexo {
            M, F
        }

        @Enumerated(EnumType.STRING)
        @Column(name = "sexo", nullable = false, length = 1)
        private Sexo sexoAutor;

        @Column(name = "email", nullable = false, unique = true)
        private String email;

        @Column(name = "data_nascimento")
        private LocalDate dataNascimento;

        @Column(name = "pais_origem", nullable = false)
        private String paisOrigem;

        @Column(name = "cpf" ,length = 11,unique = true)
        private String cpf;

        @ManyToMany
        @JoinTable(name = "autor_obra",
                joinColumns = @JoinColumn(name = "autor_id"),
                inverseJoinColumns = @JoinColumn(name = "obra_id")
        )
        private List<ObrasEntity> obras;
    }


