package io.github.wisniowa2024tc.input.backend.objects.delivery;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import jakarta.persistence.*;
import lombok.*;

/// Element regionu pracy kurierów
@Getter @Setter @Entity
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class DeliverySectorRecord extends Identified {
    @ManyToOne @JoinColumn(name = "sector_uuid")
    @NonNull private DeliverySector sector;
}
