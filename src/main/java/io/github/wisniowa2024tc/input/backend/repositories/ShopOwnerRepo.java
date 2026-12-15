package io.github.wisniowa2024tc.input.backend.repositories;

import io.github.wisniowa2024tc.input.backend.objects.user.Client;
import io.github.wisniowa2024tc.input.backend.objects.user.ShopOwner;
import io.github.wisniowa2024tc.input.backend.objects.user.User;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ShopOwnerRepo extends JpaRepository<ShopOwner, UUID> {
    Optional<ShopOwner> getShopOwnerByUser(@NonNull User user);
    Optional<ShopOwner> getShopOwnerByUuid(UUID uuid);
}
