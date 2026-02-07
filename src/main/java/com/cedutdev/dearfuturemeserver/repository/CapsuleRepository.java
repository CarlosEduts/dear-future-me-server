package com.cedutdev.dearfuturemeserver.repository;

import com.cedutdev.dearfuturemeserver.domain.Capsule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface CapsuleRepository extends JpaRepository<Capsule, UUID> {
    List<Capsule> findAllByUnlockDateBefore(LocalDateTime now);
}
