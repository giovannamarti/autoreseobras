package autoreseobras.autoreseobras.business.controller;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.service.AutoresService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutoresController {

    private final AutoresService autoresService;

    @PostMapping
    public ResponseEntity<AutoresDTO> cadastrarAutores(@RequestBody AutoresDTO dto) {
        return ResponseEntity.ok(autoresService.cadastrarAutores(dto));
    }

    @GetMapping
    public ResponseEntity<AutoresDTO> buscaAutoresPorId(@RequestParam("id") Long id) {
        AutoresDTO autores = autoresService.buscaAutoresPorId(id);
        return ResponseEntity.ok(autores);

    }

    @GetMapping("/todos")
    public ResponseEntity<List<AutoresDTO>> buscaListaAutores() {
        List<AutoresDTO> autores = autoresService.buscaListaAutores();
        return ResponseEntity.ok(autores);

    }

    @PatchMapping("/alterar")
    public ResponseEntity<AutoresDTO> alteraNomeAutores(@RequestParam("id") Long id,
                                                          @RequestParam("nome") String nome) {
        AutoresDTO autores = autoresService.alteraNomeAutores(id,nome);
        return ResponseEntity.ok(autores);


    }

    @DeleteMapping
    public ResponseEntity<Void> deletaAutorporId(@RequestParam("id") Long id) {
        autoresService.deletaAutorporId(id);
        return ResponseEntity.noContent().build();



    }


}
