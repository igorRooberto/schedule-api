package com.api.schedule_v1.usecases;

import com.api.schedule_v1.domain.entities.Professional;
import com.api.schedule_v1.exception.custom.ResourceNotFoundException;
import com.api.schedule_v1.repository.ProfessionalRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfessionalService {

    private final ProfessionalRepository professionalRepository;

    public ProfessionalService(ProfessionalRepository professionalRepository) {
        this.professionalRepository = professionalRepository;
    }

    public Professional findById(Long id){
         return professionalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profissional Não encontrado"));
    }
}
