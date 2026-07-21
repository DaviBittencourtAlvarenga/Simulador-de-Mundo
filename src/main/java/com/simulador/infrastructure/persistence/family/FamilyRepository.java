package com.simulador.infrastructure.persistence.family;

import com.simulador.domain.family.Family;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FamilyRepository extends JpaRepository<Family, Long> {

    List<Family> findByWorldId(Long worldId);
}
