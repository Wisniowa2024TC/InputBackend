package io.github.wisniowa2024tc.input.backend.objects.user;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import io.github.wisniowa2024tc.input.backend.objects.location.IntermediateLocation;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

/// Użytkownik, który wysyła paczki
@Getter @Entity @Table(name = "shop_owner")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ShopOwner extends Identified {
    /// Reszta danych sprzedawcy
    @OneToOne @JoinColumn(name = "parent_uuid")
    @NonNull @Nonnull private User user;

    /// Domyślna lokalizacja odbioru paczki przez kuriera
    @Setter
    @ManyToOne @JoinColumn(name = "default_sending_location_uuid")
    @Nullable private IntermediateLocation defaultIntermediateLocation;
}
