package io.github.wisniowa2024tc.input.backend.objects.location;

import io.github.wisniowa2024tc.input.backend.objects.user.Courier;
import io.github.wisniowa2024tc.input.backend.objects.ParcelLocation;
import jakarta.persistence.*;
import lombok.*;

/**
 * Paczka w transporcie
 */
@Setter @Getter @Entity @Table(name = "intermediate_location")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class InTransitLocation extends ParcelLocation {
    /// Który kurier dostarcza paczkę
    @OneToOne @JoinColumn(name = "courier_uuid")
    private Courier courier;
}
