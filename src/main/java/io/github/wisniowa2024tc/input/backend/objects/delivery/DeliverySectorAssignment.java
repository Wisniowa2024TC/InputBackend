package io.github.wisniowa2024tc.input.backend.objects.delivery;

import io.github.wisniowa2024tc.input.backend.objects.user.Courier;
import io.github.wisniowa2024tc.input.backend.objects.Identified;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

/**
 * Przypisanie regionu pracy kurierowi.
 * Jeden kurier może mieć więcej niż jeden sektor przypisany
 */
@Getter @Setter @Entity @Table(name = "delivery_sector_assignment")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DeliverySectorAssignment extends Identified {
    @ManyToOne @JoinColumn(name = "sector_uuid")
    @NonNull private DeliverySector sector;
    @ManyToOne @JoinColumn(name = "courier_uuid")
    @NonNull private Courier courier;
}
