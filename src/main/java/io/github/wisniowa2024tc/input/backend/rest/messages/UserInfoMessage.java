package io.github.wisniowa2024tc.input.backend.rest.messages;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.UUID;

@Setter @Getter
@AllArgsConstructor
public class UserInfoMessage {
    @NonNull @Nonnull private String username;
    @Nullable private String fullName;
    @Nullable private String phone;
    @Nullable private UUID defaultSendingLocation;
}
