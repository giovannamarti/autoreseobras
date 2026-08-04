package converter;

import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.mapper.ObrasConverter;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import dto.ObrasDTOFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ObrasConverterTest {


        @Mock
        private ObrasConverter obrasConverter;

        ObrasEntity obrasEntity;

        ObrasDTO obrasDTO;

        LocalDate data, dataobra;



        @BeforeEach
        public void setup() {
            obrasConverter= Mappers.getMapper(ObrasConverter.class);
            data = LocalDate.of(1995, 8, 21);
            dataobra = LocalDate.of(1995, 8, 21);

            obrasEntity = ObrasEntity.builder()
                    .nomeObra("O Mistério da Serra Azul")
                    .descricao("Um suspense envolvente que se passa em uma cidade isolada cercada por montanhas misteriosas.")
                    .dataPublicacao(dataobra)
                    .build();
            obrasDTO = ObrasDTOFixture
                    .build("O Mistério da Serra Azul", "Um suspense envolvente que se passa em uma cidade" +
                            " isolada cercada por montanhas misteriosas.", dataobra);

        }
    @Test
    void deveConverterParaObrasEntity(){
       ObrasEntity entity= obrasConverter.paraObrasEntity(obrasDTO);

        assertEquals(obrasEntity,entity);
    }
}








