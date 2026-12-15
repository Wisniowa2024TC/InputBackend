package io.github.wisniowa2024tc.input.backend.objects.delivery;

import io.github.wisniowa2024tc.input.backend.objects.location.ParcelMachine;
import jakarta.persistence.*;
import lombok.*;

/// Paczkomat w regionie pracy kurierów
@Getter @Setter @Entity @Table(name = "delivery_sector_parcel_machine_record")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DeliverySectorParcelMachineRecord extends DeliverySectorRecord {
    @ManyToOne @JoinColumn(name = "parcel_machine_uuid")
    @NonNull private ParcelMachine location;
}
