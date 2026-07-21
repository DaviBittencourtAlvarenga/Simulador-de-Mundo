package com.simulador.infrastructure.persistence.city;

import com.simulador.domain.city.City;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {

    List<City> findByWorldId(Long worldId);
}
