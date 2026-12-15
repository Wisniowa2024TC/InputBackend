package io.github.wisniowa2024tc.input.backend.objects.user;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.*;

@Getter @Entity @Table(name = "courier")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Courier extends Identified {
    /// Reszta danych kuriera
    @OneToOne @JoinColumn(name = "parent_uuid")
    @NonNull @Nonnull private User user;
}
