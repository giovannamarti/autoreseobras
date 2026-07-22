package autoreseobras.autoreseobras.business.service;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.mapper.AutoresConverter;
import autoreseobras.autoreseobras.business.mapper.ObrasConverter;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import autoreseobras.autoreseobras.infrastructure.exceptions.ConflictException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ResourceNotFoundException;
import autoreseobras.autoreseobras.infrastructure.repositories.AutoresRepository;
import autoreseobras.autoreseobras.infrastructure.repositories.ObrasRepository;
import autoreseobras.autoreseobras.infrastructure.security.JwtUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ObrasService {

    private final ObrasRepository obrasRepository;
    private final AutoresRepository autoresRepository;
    private final ObrasConverter obrasConverter;
    private final JwtUtil jwtUtil;

    public ObrasDTO cadastrarObras(ObrasDTO dto,String token) {
        return obrasConverter.paraObrasDTO(obrasRepository.save(obrasConverter.paraObrasEntity(dto)));

    }

    public void adicionarAutorAObra(Long obraId, Long autorId) {
        AutoresEntity autor = autoresRepository.findById(autorId)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado"));
        ObrasEntity obra = obrasRepository.findById(obraId)
                .orElseThrow(() -> new EntityNotFoundException("Obra não encontrada"));
        if (!autor.getObras().contains(obra)) {
            autor.getObras().add(obra);
        }
            autoresRepository.save(autor);

    }

    public List<ObrasDTO> buscaListaObras() {
        List<ObrasEntity> listaObras = obrasRepository.findAll();
        return obrasConverter.paraListaObrasDTO(listaObras);

    }

    public ObrasDTO buscaObrasPorId(Long id) {
        try {
            return obrasConverter.paraObrasDTO(
                    obrasRepository.findById(id).orElseThrow(
                            () -> new ResourceNotFoundException("Obra não encontrada" + id)));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException(("Obra não encontrada " + id));

        }
    }
}