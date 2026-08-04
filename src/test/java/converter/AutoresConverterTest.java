package converter;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.mapper.AutoresConverter;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import dto.AutoresDTOFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(MockitoExtension.class)

public class AutoresConverterTest {
    AutoresConverter autoresConverter;

    AutoresEntity autoresEntity;

    AutoresDTO autoresDTO;


    LocalDate data,dataobra,dataobra2;


    @BeforeEach
    public void setup(){
        autoresConverter= Mappers.getMapper(AutoresConverter.class);
        data = LocalDate.of(1995,8,21);
        dataobra = LocalDate.of(1995,8,21);
        dataobra2 = LocalDate.of(1996,6,26);
        ObrasEntity obra1 = ObrasEntity.builder()
                .nomeObra("O Mistério da Serra Azul")
                .descricao("Um suspense envolvente que se passa em uma cidade isolada cercada por montanhas misteriosas.")
                .dataPublicacao(dataobra)
                .build();
        ObrasEntity obra2 = ObrasEntity.builder()
                .nomeObra("O Segredo da Floresta")
                .descricao("Uma aventura eletrizante nas profundezas da mata.")
                .dataPublicacao(dataobra2)
                .build();
        List<ObrasEntity> listaObras = List.of(obra1, obra2);
        autoresEntity = AutoresEntity.builder()
                .nomeAutor("Lucas Ferreira")
                .sexoAutor('M')
                .email("lucas.ferreira@email.com")
                .dataNascimento(data)
                .paisOrigem("Brasil")
                .cpf("123.456.789-00")
                .build();
        autoresDTO = AutoresDTOFixture.
                build("Lucas Ferreira", 'M', "lucas.ferreira@email.com",data,
                        "Brasil","123.456.789-00");
    }
    @Test
    void deveConverterParaAutoresEntity(){
       AutoresEntity entity= autoresConverter.paraAutoresEntity(autoresDTO);

       assertEquals(autoresEntity,entity);
    }
}
