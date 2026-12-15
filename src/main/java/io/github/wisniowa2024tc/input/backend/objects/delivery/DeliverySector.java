package io.github.wisniowa2024tc.input.backend.objects.delivery;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

/// Region pracy kurierów
@Getter @Setter @Entity @Table(name = "delivery_sector")
@AllArgsConstructor @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DeliverySector extends Identified {
    @NonNull private String name;
    @Nullable private String desc;
}
