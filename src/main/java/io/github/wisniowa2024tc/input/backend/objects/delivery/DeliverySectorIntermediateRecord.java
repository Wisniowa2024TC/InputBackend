package io.github.wisniowa2024tc.input.backend.objects.delivery;

import io.github.wisniowa2024tc.input.backend.objects.location.IntermediateLocation;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

/// Sklep w regionie pracy kurierów
@Getter @Setter @Entity @Table(name = "delivery_sector_intermediate_record")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DeliverySectorIntermediateRecord extends DeliverySectorRecord {
    @ManyToOne @JoinColumn(name = "intermediate_location_uuid")
    @NonNull private IntermediateLocation location;
}
