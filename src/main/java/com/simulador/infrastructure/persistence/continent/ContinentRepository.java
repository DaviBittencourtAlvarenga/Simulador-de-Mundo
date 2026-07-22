package com.simulador.infrastructure.persistence.continent;

import com.simulador.domain.continent.Continent;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContinentRepository extends JpaRepository<Continent, Long> {

    List<Continent> findByWorldId(Long worldId);
}
