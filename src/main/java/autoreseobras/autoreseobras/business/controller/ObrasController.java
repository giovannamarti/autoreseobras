package autoreseobras.autoreseobras.business.controller;


import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.service.AutoresService;
import autoreseobras.autoreseobras.business.service.ObrasService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/obras")
@RequiredArgsConstructor
public class ObrasController {
    private final ObrasService obrasService;

    @PostMapping
    public ResponseEntity<ObrasDTO> cadastrarObras (@RequestBody ObrasDTO dto,
                                                    @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(obrasService.cadastrarObras(dto,token));
    }


    @PostMapping("/{obraId}/autores/{autorId}")
    public ResponseEntity<Void> vincularAutor(@PathVariable Long obraId, @PathVariable Long autorId) {
        String obraid = obraId.toString();
        obrasService.adicionarAutorAObra(obraId, autorId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping
    public ResponseEntity<ObrasDTO>buscaObrasporId(@RequestParam("id") Long id) {
        ObrasDTO obras = obrasService.buscaObrasPorId(id);
        return ResponseEntity.ok(obras);

    }

    @GetMapping("/todos")
    public ResponseEntity<List<ObrasDTO>>buscaListaObras() {
        List<ObrasDTO> obras = obrasService.buscaListaObras();
        return ResponseEntity.ok(obras);

    }
    @DeleteMapping
    public ResponseEntity<Void> deletaObrasporId(@RequestParam("id")String id) {
        return ResponseEntity.noContent().build();


    }

}
