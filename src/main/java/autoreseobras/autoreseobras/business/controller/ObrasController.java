package autoreseobras.autoreseobras.business.controller;


import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.service.AutoresService;
import autoreseobras.autoreseobras.business.service.ObrasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/obras")
@RequiredArgsConstructor
public class ObrasController {
    private final ObrasService obrasService;

    @PostMapping
    public ResponseEntity<ObrasDTO> cadastrarObras (@RequestBody AutoresDTO dto,
                                                    @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(obrasService.cadastrarAutores(token,dto));
    }

    @GetMapping
    public ResponseEntity<AutoresDTO>buscaObrasporId(@RequestParam("id") String id) {
        AutoresDTO autores = obrasService.buscaAutoresporId(id);
        return ResponseEntity.ok(autores);

    }
    @DeleteMapping
    public ResponseEntity<Void> deletaObrasporId(@RequestParam("id")String id) {
        return ResponseEntity.noContent().build();


    }

    @PatchMapping
    public ResponseEntity<ObrasDTO> alteraDescricaoObras(@RequestParam("descricao") String descricao,
                                                                    @RequestParam("id") String id) {


        return ResponseEntity.ok(obrasService.alteraDescricaoObras(descricao, id));
    }



}
