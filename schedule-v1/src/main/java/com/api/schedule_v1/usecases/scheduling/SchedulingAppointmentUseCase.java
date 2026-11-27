package com.api.schedule_v1.usecases.scheduling;

import com.api.schedule_v1.domain.entities.Client;
import com.api.schedule_v1.domain.entities.Professional;
import com.api.schedule_v1.domain.entities.ServiceItem;
import com.api.schedule_v1.dto.scheduling.SchedulingRequestDTO;
import com.api.schedule_v1.exception.custom.ResourceNotFoundException;
import com.api.schedule_v1.exception.custom.UnprocessableContentException;
import com.api.schedule_v1.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SchedulingAppointmentUseCase {

    private final SchedulingRepository schedulingRepository;
    private final ClientRepository clientRepository;
    private final ProfessionalRepository professionalRepository;
    private final ServiceItemRepository  serviceItemRepository;
    private final ProfessionalAvailabilityRepository professionalAvailabilityRepository;

    public Long execute(SchedulingRequestDTO dto){

        LocalDateTime appointmentDateTime = LocalDateTime.of(
                dto.appointmentDate(),
                dto.startTime()
        );

        if(appointmentDateTime.isBefore(LocalDateTime.now())){
            throw new UnprocessableContentException("Data Inválida");
        }

        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente Não encontrado"));

        ServiceItem serviceItem = serviceItemRepository.findById(dto.serviceId())
                .orElseThrow(() -> new ResourceNotFoundException("Serviço Não encontrado"));

        Professional professional = professionalRepository.findById(dto.professionalId())
                .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado"));

        if(!professional.offersService(serviceItem)){
            throw new UnprocessableContentException("O Profissional não oferece esse serviço");
        }




    }

}
