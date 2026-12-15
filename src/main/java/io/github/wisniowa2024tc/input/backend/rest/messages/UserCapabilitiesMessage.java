package io.github.wisniowa2024tc.input.backend.rest.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter
@AllArgsConstructor
public class UserCapabilitiesMessage {
    private boolean client;
    private boolean courier;
    private boolean shopOwner;
}
