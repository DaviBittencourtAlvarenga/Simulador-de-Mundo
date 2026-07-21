package com.simulador.infrastructure.persistence.profession;

import com.simulador.domain.profession.Profession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessionRepository extends JpaRepository<Profession, Long> {

    boolean existsByName(String name);
}
