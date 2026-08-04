package api.business;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.mapper.AutoresConverter;
import autoreseobras.autoreseobras.business.service.AutoresService;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import autoreseobras.autoreseobras.infrastructure.exceptions.BusinessException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ConflictException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ResourceNotFoundException;
import autoreseobras.autoreseobras.infrastructure.repositories.AutoresRepository;
import dto.AutoresDTOFixture;
import jakarta.persistence.*;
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


@ExtendWith(MockitoExtension.class)
    public class AutoresServiceTest {
    @InjectMocks
    private AutoresService autoresService;

    @Mock
    private AutoresRepository autoresRepository;

    @Mock
    private AutoresConverter autoresConverter;

    AutoresEntity autoresEntity;

    AutoresDTO autoresDTO;

    ObrasEntity obrasEntity;

    LocalDate data, dataobra, dataobra2;

    Long id, idTeste;


    @BeforeEach
    public void setup() {
        idTeste = 15L;
        id = 1L;
        data = LocalDate.of(1995, 8, 21);
        dataobra = LocalDate.of(1995, 8, 21);
        dataobra2 = LocalDate.of(1996, 6, 26);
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
                .paisOrigem("BRASIL")
                .cpf("123.456.789-00")
                .obras(null)
                .build();
        autoresDTO = AutoresDTOFixture.
                build("Lucas Ferreira", 'M', "lucas.ferreira@email.com", data,
                        "BRASIL", "123.456.789-00");
    }

    @Test
    void deveCadastrarAutoresComSucesso() {

        when(autoresConverter.paraAutoresEntity(autoresDTO))
                .thenReturn(autoresEntity);

        when(autoresRepository.save(any(AutoresEntity.class)))
                .thenReturn(autoresEntity);

        when(autoresConverter.paraAutoresDTO(autoresEntity))
                .thenReturn(autoresDTO);

        AutoresDTO dto = autoresService.cadastrarAutores(autoresDTO);

        assertEquals(autoresDTO, dto);

        verify(autoresRepository).save(autoresEntity);
    }


    @Test
    void naoDeveCadastrarAutoresCasoAutoresDTONull() {
        BusinessException e = assertThrows(BusinessException.class, () -> autoresService.cadastrarAutores(null));
        assertThat(e, notNullValue());
        assertThat(e.getMessage(), is("Erro ao cadastrar autores"));
        assertThat(e.getCause(), notNullValue());
        assertThat(e.getCause().getMessage(), is("Os dados do autor são obrigatórios"));
        verifyNoInteractions(autoresConverter, autoresRepository);


    }

    @Test
    void deveBuscarAutoresPorId() {
        when(autoresRepository.findById(id)).thenReturn(Optional.of(autoresEntity));
        when(autoresConverter.paraAutoresDTO(autoresEntity)).thenReturn(autoresDTO);

        AutoresDTO dto = autoresService.buscaAutoresPorId(id);

        verify(autoresRepository).findById(id);
        verify(autoresConverter).paraAutoresDTO(autoresEntity);
        assertEquals(dto, autoresDTO);

    }

    @Test
    void deveRetornarResourceNotFoundExceptionCasoAutorNaoEncontrado() {

        ResourceNotFoundException e = assertThrows(ResourceNotFoundException.class, () -> autoresService.buscaAutoresPorId(idTeste));
        assertThat(e, notNullValue());
        assertThat(e.getMessage(), is("Autor não encontrado " + idTeste));

    }

    @Test
    void deveBuscarListaAutores() {
        AutoresEntity autoresEntity = new AutoresEntity();
        AutoresDTO autoresDTO = new AutoresDTO();

        List<AutoresEntity> listaEntities = List.of(autoresEntity);
        List<AutoresDTO> listaDtosEsperada = List.of(autoresDTO);

        when(autoresRepository.findAll()).thenReturn(listaEntities);
        when(autoresConverter.paraListaAutoresDTO(listaEntities)).thenReturn(listaDtosEsperada);

        List<AutoresDTO> listaRetornada = autoresService.buscaListaAutores();

        verify(autoresRepository).findAll();
        verify(autoresConverter).paraListaAutoresDTO(listaEntities);

        assertEquals(listaDtosEsperada, listaRetornada);
        assertEquals(1, listaRetornada.size());

    }

    @Test
    void devealterarNomeDeautoresComSucesso() {
        when(autoresRepository.findById(id)).thenReturn(Optional.of(autoresEntity));
        when(autoresRepository.save(autoresEntity)).thenReturn((autoresEntity));
        when(autoresConverter.paraAutoresDTO(autoresEntity)).thenReturn(autoresDTO);

        AutoresDTO dto = autoresService.alteraNomeAutores(1L, "Giovanna");

        assertEquals(dto, autoresDTO);
        verify(autoresRepository).findById(id);
        verify(autoresRepository).save(autoresEntity);
        verify(autoresConverter).paraAutoresDTO(autoresEntity);
        verifyNoMoreInteractions(autoresRepository, autoresConverter);

    }

    @Test
    void naoDeveAlterarNomeautoressCasoAutoresNãoEncontrado() {
        ResourceNotFoundException e = assertThrows(ResourceNotFoundException.class, () -> autoresService.alteraNomeAutores
                (idTeste, "Giovanna"));
        assertThat(e.getMessage(), is("Autor não encontrado" + idTeste));
        verify(autoresRepository).findById(idTeste);
        verify(autoresRepository, never()).save(any());
    }


    @Test
    void deveDeletarAutoresComSucesso() {
        doNothing().when(autoresRepository).deleteById(1L);

        autoresService.deletaAutorporId(1L);

        verify(autoresRepository).deleteById(1L);


    }
}
