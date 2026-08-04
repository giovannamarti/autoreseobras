import autoreseobras.autoreseobras.business.controller.AutoresController;
import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.service.AutoresService;
import dto.AutoresDTOFixture;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.time.LocalDate;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class AutoresControllerTest {

    @InjectMocks
    AutoresController controller;

    @Mock
    AutoresService autoresService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private String url, url_Alterar;

    private AutoresDTO autoresDTO;

    private Long id;

    LocalDate data;

    @BeforeEach
    void setup() throws JsonProcessingException {
        id = 1L;
        data = LocalDate.of(1995, 8, 21);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).alwaysDo(print()).build();
        url = "/autores";
        url_Alterar = "/autores/alterar";

        autoresDTO = AutoresDTOFixture.
                build("Lucas Ferreira", 'M', "lucas.ferreira@email.com", data,
                        "Brasil", "123.456.789-00");

    }

    @Test
    void deveCadastrarAutoresComSucesso() throws Exception {

        String json = objectMapper.writeValueAsString(autoresDTO);

        when(autoresService.cadastrarAutores(autoresDTO)).thenReturn(autoresDTO);

        mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(json)
        ).andExpect(status().isOk());

        verify(autoresService).cadastrarAutores(autoresDTO);
        verifyNoMoreInteractions(autoresService);
    }

    @Test
    void NaodeveCadastrarAutoresCasoJsonNull() throws Exception {


        mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(autoresService);


    }

    @Test
    void deveAlterarNomesDeAutoresComSucesso() throws Exception {
        when(autoresService.alteraNomeAutores(1L, "Lucas Ferreira")).thenReturn(autoresDTO);

        mockMvc.perform(patch(url_Alterar)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("id", "1")
                .param("nome", "Lucas Ferreira")
        ).andExpect(status().isOk());

        verify(autoresService).alteraNomeAutores(1L, "Lucas Ferreira");
        verifyNoMoreInteractions(autoresService);

    }

    @Test
    void NaodeveAlterarNomesDeAutoresComSucesso() throws Exception {

        mockMvc.perform(patch(url_Alterar)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(autoresService);

    }

    @Test
    void deveBuscarAutoresPorId() throws Exception {
        when(autoresService.buscaAutoresPorId(id)).thenReturn(autoresDTO);

        mockMvc.perform(get(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("id", "1")
        ).andExpect(status().isOk());

        verify(autoresService).buscaAutoresPorId(1L);
        verifyNoMoreInteractions(autoresService);


    }

    @Test
    void NaodeveBuscarAutoresPorIdCasoParametroNull() throws Exception {

        mockMvc.perform(get(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(autoresService);

    }

    @Test
    void deveDeletarAutoresPorId() throws Exception {
        doNothing().when(autoresService).deletaAutorporId(id);

        mockMvc.perform(delete(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("id", "1")
        ).andExpect(status().isNoContent());

        verify(autoresService).deletaAutorporId(id);
        verifyNoMoreInteractions(autoresService);


    }

    @Test
    void NaoDeveDeletarDadosDeAutoresCasoParametroNull() throws Exception {

        mockMvc.perform(delete(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(autoresService);
    }
}