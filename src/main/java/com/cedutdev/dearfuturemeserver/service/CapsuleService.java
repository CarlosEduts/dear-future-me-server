package com.cedutdev.dearfuturemeserver.service;

import com.cedutdev.dearfuturemeserver.domain.Capsule;
import com.cedutdev.dearfuturemeserver.dto.CapsuleRequestDTO;
import com.cedutdev.dearfuturemeserver.dto.CapsuleResponseDTO;
import com.cedutdev.dearfuturemeserver.repository.CapsuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CapsuleService {

    private final CapsuleRepository capsuleRepository;

    public CapsuleResponseDTO createCapsule(CapsuleRequestDTO data) {
        Capsule newCapsule = new Capsule();
        newCapsule.setMessage(data.message());
        newCapsule.setUnlockDate(data.unlockDate());

        Capsule savedCapsule = capsuleRepository.save(newCapsule);
        return mapToResponseDTO(savedCapsule);
    }

    public CapsuleResponseDTO getCapsuleToOpen(UUID id) {
        Capsule capsule = capsuleRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatusCode.valueOf(404),
                String.format("Capsule with id %s not found", id.toString()))
        );

        if (capsule.getUnlockDate().isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(403), "Capsule not unlocked");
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
