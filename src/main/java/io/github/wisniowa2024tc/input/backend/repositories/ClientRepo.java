package io.github.wisniowa2024tc.input.backend.repositories;

import io.github.wisniowa2024tc.input.backend.objects.user.Client;
import io.github.wisniowa2024tc.input.backend.objects.user.User;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClientRepo extends JpaRepository<Client, UUID> {
    Optional<Client> getClientByUser(@NonNull User user);
    Optional<Client> getClientByUuid(UUID uuid);
}
