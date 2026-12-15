package io.github.wisniowa2024tc.input.backend.objects.user;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import io.github.wisniowa2024tc.input.backend.objects.location.ParcelMachine;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

/**
 * Użytkownik jest klientem
 */
@Getter @Entity @Table(name = "client")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Client extends Identified {
    /// Reszta danych klienta
    @OneToOne @JoinColumn(name = "parent_uuid")
    @NonNull @Nonnull private User user;

    /// Ulubiony paczkomat klienta, gdzie chce odbierać paczki
    @ManyToOne @JoinColumn(name = "default_parcel_machine_uuid")
    @Nullable private ParcelMachine defaultParcelMachine;
}
