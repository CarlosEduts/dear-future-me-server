package com.cedutdev.dearfuturemeserver.controller;

import com.cedutdev.dearfuturemeserver.domain.Capsule;
import com.cedutdev.dearfuturemeserver.dto.CapsuleRequestDTO;
import com.cedutdev.dearfuturemeserver.dto.CapsuleResponseDTO;
import com.cedutdev.dearfuturemeserver.service.CapsuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("capsule")
public class CapsuleController {

    private final CapsuleService capsuleService;

    @GetMapping("/count")
    public ResponseEntity<Long> countCapsule() {
        return ResponseEntity.ok(capsuleService.countCapsule());
    }

    @PostMapping
    public ResponseEntity<CapsuleResponseDTO> createCapsule(@RequestBody CapsuleRequestDTO capsuleRequestDTO) {
        return ResponseEntity.ok(capsuleService.createCapsule(capsuleRequestDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CapsuleResponseDTO> getCapsuleToOpen(@PathVariable UUID id) {
        return ResponseEntity.ok(capsuleService.getCapsuleToOpen(id));
    }

}
