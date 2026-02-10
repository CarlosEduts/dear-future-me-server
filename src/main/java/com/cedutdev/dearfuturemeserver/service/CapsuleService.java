package com.cedutdev.dearfuturemeserver.service;

import com.cedutdev.dearfuturemeserver.domain.Capsule;
import com.cedutdev.dearfuturemeserver.dto.CapsuleRequestDTO;
import com.cedutdev.dearfuturemeserver.dto.CapsuleResponseDTO;
import com.cedutdev.dearfuturemeserver.exception.CapsuleLockedException;
import com.cedutdev.dearfuturemeserver.exception.CapsuleNotFoundException;
import com.cedutdev.dearfuturemeserver.repository.CapsuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CapsuleService {

    private final CapsuleRepository capsuleRepository;

    public Long countCapsule(){
        return capsuleRepository.count();
    }

    public CapsuleResponseDTO createCapsule(CapsuleRequestDTO data) {
        Capsule newCapsule = new Capsule();
        newCapsule.setMessage(data.message());
        newCapsule.setUnlockDate(data.unlockDate());

        Capsule savedCapsule = capsuleRepository.save(newCapsule);
        return mapToResponseDTO(savedCapsule);
    }

    public CapsuleResponseDTO getCapsuleToOpen(UUID id) {
        Capsule capsule = capsuleRepository
                .findById(id)
                .orElseThrow(() -> new CapsuleNotFoundException("Capsule with id " + id + " not found"));

        LocalDateTime unlockDate = capsule.getUnlockDate();
        if (unlockDate.isAfter(LocalDateTime.now())) {
            throw new CapsuleLockedException("Capsule with id " + id + " is locked, will be available at [" + unlockDate + "]");
        }

        return mapToResponseDTO(capsule);
    }

    private CapsuleResponseDTO mapToResponseDTO(Capsule capsule) {
        return new CapsuleResponseDTO(
                capsule.getId(),
                capsule.getMessage(),
                capsule.getCreatedAt(),
                capsule.getUnlockDate()
        );
    }
}
