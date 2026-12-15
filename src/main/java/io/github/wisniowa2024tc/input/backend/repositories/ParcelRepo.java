package io.github.wisniowa2024tc.input.backend.repositories;

import io.github.wisniowa2024tc.input.backend.objects.Parcel;
import io.github.wisniowa2024tc.input.backend.objects.user.Client;
import io.github.wisniowa2024tc.input.backend.objects.user.ShopOwner;
import io.github.wisniowa2024tc.input.backend.objects.user.User;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.UUID;

@Repository
public interface ParcelRepo extends JpaRepository<Parcel, UUID> {
	ArrayList<Parcel> getAllBySentBy(@NonNull ShopOwner sentBy);
	ArrayList<Parcel> getAllBySentTo(@NonNull Client sentTo);
}
