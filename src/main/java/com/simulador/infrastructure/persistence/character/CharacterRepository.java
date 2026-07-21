package com.simulador.infrastructure.persistence.character;

import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.character.LifeStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<CharacterEntity, Long> {

    List<CharacterEntity> findByWorldId(Long worldId);

    List<CharacterEntity> findByWorldIdAndLifeStatus(Long worldId, LifeStatus lifeStatus);
}
