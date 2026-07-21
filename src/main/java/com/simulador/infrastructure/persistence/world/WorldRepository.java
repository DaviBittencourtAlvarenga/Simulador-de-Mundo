package com.simulador.infrastructure.persistence.world;

import com.simulador.domain.world.World;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorldRepository extends JpaRepository<World, Long> {
}
