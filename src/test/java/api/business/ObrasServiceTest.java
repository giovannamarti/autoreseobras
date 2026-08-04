package api.business;

import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.mapper.ObrasConverter;
import autoreseobras.autoreseobras.business.service.ObrasService;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import autoreseobras.autoreseobras.infrastructure.exceptions.BusinessException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ResourceNotFoundException;
import autoreseobras.autoreseobras.infrastructure.repositories.ObrasRepository;
import dto.ObrasDTOFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ObrasServiceTest {

    @InjectMocks
    private ObrasService obrasService;

    @Mock
    private ObrasRepository obrasRepository;

    @Mock
    private ObrasConverter obrasConverter;

    ObrasEntity obrasEntity;

    ObrasDTO obrasDTO;

    LocalDate data, dataobra;

    AutoresEntity autoresEntity;

    Long id, idTeste;

    @BeforeEach
    public void setup() {
        idTeste= 15L;
        id=1L;
        data = LocalDate.of(1995, 8, 21);
        dataobra = LocalDate.of(1995, 8, 21);
        autoresEntity = AutoresEntity.builder()
                .nomeAutor("Lucas Ferreira")
                .sexoAutor('M')
                .email("lucas.ferreira@email.com")
                .dataNascimento(data)
                .paisOrigem("Brasil")
                .cpf("123.456.789-00")
                .build();
        List<AutoresEntity> listaAutores = List.of(autoresEntity);
        obrasEntity = ObrasEntity.builder()
                .nomeObra("O Mistério da Serra Azul")
                .descricao("Um suspense envolvente que se passa em uma cidade isolada cercada por montanhas misteriosas.")
                .dataPublicacao(dataobra)
                //.autores(listaAutores)
                .build();
        obrasDTO = ObrasDTOFixture
                .build("O Mistério da Serra Azul", "Um suspense envolvente que se passa em uma cidade" +
                        " isolada cercada por montanhas misteriosas.", dataobra);

    }

    @Test
    void deveCadastrarObrasComSucesso() {

            when(obrasConverter.paraObrasEntity(obrasDTO))
                    .thenReturn(obrasEntity);

            when(obrasRepository.save(any(ObrasEntity.class)))
                    .thenReturn(obrasEntity);

            when(obrasConverter.paraObrasDTO(obrasEntity))
                    .thenReturn(obrasDTO);

            ObrasDTO dto = obrasService.cadastrarObras(obrasDTO);

            assertEquals(obrasDTO, dto);

            verify(obrasRepository).save(obrasEntity);

    }

    @Test
    void naoDeveCadastrarObrasCasoObrasDTONull() {
        BusinessException e = assertThrows(BusinessException.class, () -> obrasService.cadastrarObras(null));
        assertThat(e, notNullValue());
        assertThat(e.getMessage(), is("Erro ao cadastrar obras"));
        assertThat(e.getCause(), notNullValue());
        assertThat(e.getCause().getMessage(), is("Os dados da obra são obrigatórios"));
        verifyNoInteractions(obrasConverter, obrasRepository);


    }

    @Test
    void deveBuscarObrasPorId() {
        when(obrasRepository.findById(id)).thenReturn(Optional.of(obrasEntity));
        when(obrasConverter.paraObrasDTO(obrasEntity)).thenReturn(obrasDTO);

        ObrasDTO dto = obrasService.buscaObrasPorId(id);

        verify(obrasRepository).findById(id);
        verify(obrasConverter).paraObrasDTO(obrasEntity);
        assertEquals(dto, obrasDTO);

    }

    @Test
    void deveRetornarResourceNotFoundExceptionCasoObraNaoEncontrada() {

        ResourceNotFoundException e = assertThrows(ResourceNotFoundException.class, () -> obrasService.buscaObrasPorId(idTeste));
        assertThat(e, notNullValue());
        assertThat(e.getMessage(), is("Obra não encontrada " + idTeste));

    }

    @Test
    void deveBuscarListaObras() {

        List<ObrasEntity> listaEntities = List.of(obrasEntity);
        List<ObrasDTO> listaDtosEsperada = List.of(obrasDTO);

        when(obrasRepository.findAll()).thenReturn(listaEntities);
        when(obrasConverter.paraListaObrasDTO(listaEntities)).thenReturn(listaDtosEsperada);

        List<ObrasDTO> listaRetornada = obrasService.buscaListaObras();

        verify(obrasRepository).findAll();
        verify(obrasConverter).paraListaObrasDTO(listaEntities);

        assertEquals(listaDtosEsperada, listaRetornada);
        assertEquals(1, listaRetornada.size());

    }

    @Test
    void deveAlterarObrasComSucesso() {
        when(obrasRepository.findById(id)).thenReturn(Optional.ofNullable(obrasEntity));
        when(obrasRepository.save(obrasEntity)).thenReturn((obrasEntity));
        when(obrasConverter.paraObrasDTO(obrasEntity)).thenReturn(obrasDTO);

        ObrasDTO dto = obrasService.alteraNomeObras(1L,"A Chapeuzinho Vermelho");

        assertEquals(dto, obrasDTO);
        verify(obrasRepository).findById(id);
        verify(obrasRepository).save(obrasEntity);
        verify(obrasConverter).paraObrasDTO(obrasEntity);
        verifyNoMoreInteractions(obrasRepository, obrasConverter);
    }

    @Test
   void naodeveAlterarNomeobraCasoObraNaoEncontrada() {

            ResourceNotFoundException e = assertThrows(ResourceNotFoundException.class, () -> obrasService.alteraNomeObras
                    (idTeste,"Chapeuzinho Vermelho"));
        assertThat(e.getMessage(), is("Obra não encontrada" + idTeste));
        verify(obrasRepository).findById(idTeste);
        verify(obrasRepository, never()).save(any());


    }


    @Test
    void deveDeletarObrasComSucesso() {
        doNothing().when(obrasRepository).deleteById(id);

        obrasService.deletaObrasporId(id);

        verify(obrasRepository).deleteById(id);

    }
    }




