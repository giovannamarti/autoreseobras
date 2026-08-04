package autoreseobras.autoreseobras.business.service;

import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.business.mapper.ObrasConverter;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import autoreseobras.autoreseobras.infrastructure.exceptions.BusinessException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ResourceNotFoundException;
import autoreseobras.autoreseobras.infrastructure.repositories.AutoresRepository;
import autoreseobras.autoreseobras.infrastructure.repositories.ObrasRepository;
import autoreseobras.autoreseobras.infrastructure.security.JwtUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.swing.*;
import java.util.List;

import static org.springframework.util.Assert.notNull;


@Service
@RequiredArgsConstructor
public class ObrasService {

    private final ObrasRepository obrasRepository;
    private final AutoresRepository autoresRepository;
    private final ObrasConverter obrasConverter;
    private final JwtUtil jwtUtil;

    public ObrasDTO cadastrarObras(ObrasDTO dto) {
        try {
            notNull(dto, "Os dados da obra são obrigatórios");
        return obrasConverter.paraObrasDTO(obrasRepository.save(obrasConverter.paraObrasEntity(dto)));
        } catch (Exception e) {
            throw new BusinessException("Erro ao cadastrar obras", e);
        }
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
        public ObrasDTO alteraNomeObras (Long id, String nome){

           ObrasEntity entity = obrasRepository.findById(id).orElseThrow(
                    () -> new ResourceNotFoundException("Obra não encontrada" + id));
            entity.setNomeObra(nome);
            obrasRepository.save(entity);

            return obrasConverter.paraObrasDTO(entity);


    }
        public void deletaObrasporId(Long id){
            obrasRepository.deleteById(id);

        }
    }


