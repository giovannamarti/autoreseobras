package autoreseobras.autoreseobras.infrastructure.repositories;

import autoreseobras.autoreseobras.infrastructure.entities.AutoresEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AutoresRepository extends JpaRepository<AutoresEntity,Long> {


}
