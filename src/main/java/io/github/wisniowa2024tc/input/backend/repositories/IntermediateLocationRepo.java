package io.github.wisniowa2024tc.input.backend.repositories;

import io.github.wisniowa2024tc.input.backend.objects.AccessCode;
import io.github.wisniowa2024tc.input.backend.objects.location.IntermediateLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface IntermediateLocationRepo extends JpaRepository<IntermediateLocation, UUID> {
    Optional<IntermediateLocation> getIntermediateLocationByUuid(UUID uuid);
}
