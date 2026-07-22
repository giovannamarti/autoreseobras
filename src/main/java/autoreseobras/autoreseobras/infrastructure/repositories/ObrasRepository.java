package autoreseobras.autoreseobras.infrastructure.repositories;

import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import autoreseobras.autoreseobras.infrastructure.entities.ObrasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ObrasRepository extends JpaRepository<ObrasEntity,Long> {

}

