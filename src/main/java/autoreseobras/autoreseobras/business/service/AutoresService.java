package autoreseobras.autoreseobras.business.service;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.business.mapper.AutoresConverter;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.exceptions.ConflictException;
import autoreseobras.autoreseobras.infrastructure.exceptions.ResourceNotFoundException;
import autoreseobras.autoreseobras.infrastructure.repositories.AutoresRepository;
import autoreseobras.autoreseobras.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutoresService {


    private final AutoresRepository autoresRepository;
    private final AutoresConverter autoresConverter;
    private final JwtUtil jwtUtil;

    public AutoresDTO cadastrarAutores(AutoresDTO dto,String token) {

        String paisOrigem = dto.getPaisOrigem().toUpperCase();

        if ("BRASIL".equals(paisOrigem) && (dto.getCpf() == null || dto.getCpf().isEmpty())) {
            throw new ConflictException("CPF obrigatório para país de origem Brasil.");
        }

        if (!"BRASIL".equals(paisOrigem) && dto.getCpf() != null && !dto.getCpf().isEmpty()) {
            throw new ConflictException("CPF só deve ser informado quando o país de origem for Brasil.");
        }
        return autoresConverter.paraAutoresDTO(autoresRepository.save(autoresConverter.paraAutoresEntity(dto)));

    }

    public AutoresDTO buscaAutoresPorId(Long id) {
        try {
            return autoresConverter.paraAutoresDTO(
                    autoresRepository.findById(id).orElseThrow(
                            () -> new ResourceNotFoundException("Autor não encontrado " + id)));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException(("Autor não encontrado " + id));

        }

    }

    public List<AutoresDTO>buscaListaAutores(){
        List<AutoresEntity> listaAutores = autoresRepository.findAll();
        return autoresConverter.paraListaAutoresDTO(listaAutores);
    }


        public void deletaAutorporId(Long id) {
           autoresRepository.deleteById(id);
        }


    }







