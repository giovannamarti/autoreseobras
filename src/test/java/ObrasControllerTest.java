import autoreseobras.autoreseobras.business.controller.ObrasController;
import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.service.ObrasService;
import com.fasterxml.jackson.core.JsonProcessingException;
import dto.ObrasDTOFixture;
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

import java.time.LocalDate;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class ObrasControllerTest {

    @InjectMocks
    ObrasController controller;

    @Mock
    ObrasService obrasService;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private String url, url_Alterar;

    private ObrasDTO obrasDTO;

    LocalDate dataobra;

    private Long id;

    @BeforeEach
    void setup() throws JsonProcessingException {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).alwaysDo(print()).build();
        url = "/obras";
        url_Alterar = "/obras/alterar";
        dataobra = LocalDate.of(2010, 10, 12);
        id=1L;



        obrasDTO = ObrasDTOFixture
                .build("O Mistério da Serra Azul", "Um suspense envolvente que se passa em uma cidade" +
                        " isolada cercada por montanhas misteriosas.", dataobra);
    }
    @Test
    void CadastrarObrasComSucesso() throws Exception {

        String json = objectMapper.writeValueAsString(obrasDTO);

        when(obrasService.cadastrarObras(obrasDTO)).thenReturn(obrasDTO);

        mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(json)
        ).andExpect(status().isOk());

        verify(obrasService).cadastrarObras(obrasDTO);
        verifyNoMoreInteractions(obrasService);



    }

    @Test
    void NaodeveCadastrarObrasCasoJsonNull() throws Exception {


        mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(obrasService);


    }
    @Test
    void deveAlterarNomesDeObrasComSucesso() throws Exception {
        when(obrasService.alteraNomeObras(1L,"O Mistério da Serra Azul")).thenReturn(obrasDTO);

            mockMvc.perform(patch(url_Alterar)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("id","1")
                .param("nome","O Mistério da Serra Azul")
        ).andExpect(status().isOk());

        verify(obrasService).alteraNomeObras(1L,"O Mistério da Serra Azul");
        verifyNoMoreInteractions(obrasService);


    }

    @Test
    void NaodeveAlterarNomesDeObrasComSucesso() throws Exception {

        mockMvc.perform(patch(url_Alterar)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(obrasService);


        }
    @Test
    void deveBuscarObrasPorId() throws Exception {
        when(obrasService.buscaObrasPorId(id)).thenReturn(obrasDTO);

        mockMvc.perform(get(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("id","1")
        ).andExpect(status().isOk());

        verify(obrasService).buscaObrasPorId(1L);
        verifyNoMoreInteractions(obrasService);


        }
    @Test
    void NaodeveBuscarObrasPorIdCasoParametroNull() throws Exception {

        mockMvc.perform(get(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(obrasService);

    }

    @Test
    void deveDeletarObrasPorId() throws Exception{
        doNothing().when(obrasService).deletaObrasporId(id);

        mockMvc.perform(delete(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .param("id","1")
        ).andExpect(status().isNoContent());

        verify(obrasService).deletaObrasporId(id);
        verifyNoMoreInteractions(obrasService);


    }
    @Test
    void NaoDeveDeletarDadosDeObrasCasoParametroNull() throws Exception {

        mockMvc.perform(delete(url)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        ).andExpect(status().isBadRequest());

        verifyNoMoreInteractions(obrasService);
    }

}
