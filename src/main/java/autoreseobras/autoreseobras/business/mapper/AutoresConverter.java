package autoreseobras.autoreseobras.business.mapper;

import autoreseobras.autoreseobras.business.dtos.AutoresDTO;
import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper (componentModel = "spring")
public interface AutoresConverter {
    @Mapping(source = "id", target= "id")
    @Mapping(source = "dataNascimento",target = "dataNascimento")
    AutoresEntity paraAutoresEntity(AutoresDTO dto);

    AutoresDTO paraAutoresDTO (AutoresEntity entity);

    List<AutoresEntity> paraListaAutoresEntity(List<AutoresDTO> dtos);

    List<AutoresDTO> paraListaAutoresDTO(List<AutoresEntity> entities);

}
