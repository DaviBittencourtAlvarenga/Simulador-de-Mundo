package com.simulador.infrastructure.persistence.event;

import com.simulador.domain.event.HistoricalEvent;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricalEventRepository extends JpaRepository<HistoricalEvent, Long> {

    List<HistoricalEvent> findByWorldIdOrderByEventYearAscIdAsc(Long worldId);

    List<HistoricalEvent> findByCharacterIdOrderByEventYearAscIdAsc(Long characterId);

    List<HistoricalEvent> findByCityIdOrderByEventYearAscIdAsc(Long cityId);

    List<HistoricalEvent> findByFamilyIdOrderByEventYearAscIdAsc(Long familyId);
}
