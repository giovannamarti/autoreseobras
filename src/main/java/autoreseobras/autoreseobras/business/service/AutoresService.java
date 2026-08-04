package autoreseobras.autoreseobras.business.service;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.mapper.AutoresConverter;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.exceptions.BusinessException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ConflictException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ResourceNotFoundException;
import autoreseobras.autoreseobras.infrastructure.repositories.AutoresRepository;
import autoreseobras.autoreseobras.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.util.Assert.notNull;

@Service
@RequiredArgsConstructor
public class AutoresService {


    private final AutoresRepository autoresRepository;
    private final AutoresConverter autoresConverter;
    private final JwtUtil jwtUtil;

    public AutoresDTO cadastrarAutores(AutoresDTO dto) {

        try {
            notNull(dto, "Os dados do autor são obrigatórios");

        String paisOrigem = dto.getPaisOrigem().toUpperCase();

        if ("BRASIL".equals(paisOrigem) && (dto.getCpf() == null || dto.getCpf().isEmpty())) {
            throw new ConflictException("CPF obrigatório para país de origem Brasil.");
        }

        if (!"BRASIL".equals(paisOrigem) && dto.getCpf() != null && !dto.getCpf().isEmpty()) {
            throw new ConflictException("CPF só deve ser informado quando o país de origem for Brasil.");
        }
        return autoresConverter.paraAutoresDTO(autoresRepository.save(autoresConverter.paraAutoresEntity(dto)));
        } catch (Exception e) {
            throw new BusinessException("Erro ao cadastrar autores", e);
        }
    }

    public AutoresDTO buscaAutoresPorId(Long id) {


            AutoresEntity entity = autoresRepository.findById(id).orElseThrow(
                    () -> new ResourceNotFoundException("Autor não encontrado " + id));


            return  autoresConverter.paraAutoresDTO(entity);


    }

    public List<AutoresDTO>buscaListaAutores() {
        List<AutoresEntity> listaAutores = autoresRepository.findAll();
        return autoresConverter.paraListaAutoresDTO(listaAutores);

    }
    public AutoresDTO alteraNomeAutores(Long id, String nome) {

        AutoresEntity entity = autoresRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Autor não encontrado" + id));
        entity.setNomeAutor(nome);
        autoresRepository.save(entity);

        return autoresConverter.paraAutoresDTO(entity);
    }

    public void deletaAutorporId(Long id) {
           autoresRepository.deleteById(id);
        }


    }







