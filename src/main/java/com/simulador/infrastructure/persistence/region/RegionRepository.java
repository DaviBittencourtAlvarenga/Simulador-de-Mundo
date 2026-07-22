package com.simulador.infrastructure.persistence.region;

import com.simulador.domain.region.Region;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegionRepository extends JpaRepository<Region, Long> {

    List<Region> findByContinentId(Long continentId);

    List<Region> findByWorldId(Long worldId);
}
