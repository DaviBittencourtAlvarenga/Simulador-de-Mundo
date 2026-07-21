package com.simulador.application.profession;

import com.simulador.domain.profession.Profession;
import com.simulador.infrastructure.persistence.profession.ProfessionRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfessionService {

    private final ProfessionRepository professionRepository;

    public ProfessionService(ProfessionRepository professionRepository) {
        this.professionRepository = professionRepository;
    }

    @Transactional
    public ProfessionResponse create(CreateProfessionRequest request) {
        if (professionRepository.existsByName(request.name())) {
            throw new ProfessionAlreadyExistsException(request.name());
        }

        Profession profession = Profession.create(
                request.name(),
                request.category(),
                request.averageIncome(),
                request.minimumAge()
        );

        return ProfessionResponse.from(professionRepository.save(profession));
    }

    @Transactional(readOnly = true)
    public List<ProfessionResponse> findAll() {
        return professionRepository.findAll()
                .stream()
                .map(ProfessionResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProfessionResponse findById(Long id) {
        return professionRepository.findById(id)
                .map(ProfessionResponse::from)
                .orElseThrow(() -> new ProfessionNotFoundException(id));
    }
}
