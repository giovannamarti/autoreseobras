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
    public ResponseEntity<AutoresDTO> cadastrarAutores (@RequestBody AutoresDTO dto){
        return ResponseEntity.ok(autoresService.cadastrarAutores(dto));
    }

    @GetMapping
    public ResponseEntity<AutoresDTO>buscaAutoresPorId(@RequestParam("id") String id) {
        AutoresDTO autores = autoresService.buscaAutoresPorId(id);
        return ResponseEntity.ok(autores);

    }

   @DeleteMapping
    public ResponseEntity<Void> deletaAutorporId(@RequestParam("id")String id) {
       return ResponseEntity.noContent().build();


   }



}
