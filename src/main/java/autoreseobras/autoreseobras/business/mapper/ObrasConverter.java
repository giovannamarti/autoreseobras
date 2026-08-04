package autoreseobras.autoreseobras.business.mapper;


import autoreseobras.autoreseobras.business.dtos.ObrasDTO;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


    @Mapper(componentModel = "spring")
    public interface ObrasConverter {
        @Mapping(source = "dataPublicacao",target = "dataPublicacao")
        ObrasEntity paraObrasEntity(ObrasDTO dto);

        ObrasDTO paraObrasDTO (ObrasEntity entity);

        List<ObrasDTO> paraListaObrasDTO(List<ObrasEntity> entities);

    }








