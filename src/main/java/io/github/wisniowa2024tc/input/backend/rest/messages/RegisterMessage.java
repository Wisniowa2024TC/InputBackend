package io.github.wisniowa2024tc.input.backend.rest.messages;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
@AllArgsConstructor
public class RegisterMessage {
    @Nonnull private String username;
    @Nonnull private String password;
    @Nullable private String fullName;
    @Nullable private String phone;
}
