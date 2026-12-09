package io.github.wisniowa2024tc.input.backend.objects;

import io.github.wisniowa2024tc.input.backend.objects.location.IntermediateLocation;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

import java.util.ArrayList;
import java.util.UUID;

@Setter @Getter
@Entity @Table(name = "users")
@AllArgsConstructor @RequiredArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends Identified {
    @NonNull @Nonnull private String username;
    @NonNull @Nonnull private String password;
    @Nullable private String fullName;
    @Nullable private String phone;
    @ManyToOne @JoinColumn(name = "default_sending_location_uuid")
    @Nullable private IntermediateLocation defaultSendingLocation; // Gdzie paczka jest, zanim trafi do paczkomatu
}
