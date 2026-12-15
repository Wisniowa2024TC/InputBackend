package io.github.wisniowa2024tc.input.backend.objects.user;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

@Setter @Getter
@Entity @Table(name = "users")
@AllArgsConstructor @RequiredArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends Identified {
    @NonNull @Nonnull private String username;
    @NonNull @Nonnull private String password;
    @Nullable private String fullName;
    @Nullable private String phone;
}
