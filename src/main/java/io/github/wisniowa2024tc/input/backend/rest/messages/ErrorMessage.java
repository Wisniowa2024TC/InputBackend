package io.github.wisniowa2024tc.input.backend.rest.messages;

import jakarta.annotation.Nonnull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
@AllArgsConstructor
public class ErrorMessage {
    @Nonnull private String errorName;
    @Nonnull private String errorDesc;
}
