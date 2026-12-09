package io.github.wisniowa2024tc.input.backend.rest;

import io.github.wisniowa2024tc.input.backend.objects.LoginToken;
import io.github.wisniowa2024tc.input.backend.objects.Parcel;
import io.github.wisniowa2024tc.input.backend.objects.User;
import io.github.wisniowa2024tc.input.backend.rest.messages.LoginMessage;
import io.github.wisniowa2024tc.input.backend.rest.messages.RegisterMessage;
import io.github.wisniowa2024tc.input.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired private UserService userService;

    @PostMapping(path = "register")
    public ResponseEntity<UUID> register(@RequestBody RegisterMessage user) {
        User savedUser = userService.createUser(new User(
                user.getUsername(), user.getPassword()
        ));
        // Automatically login the user
        return login(new LoginMessage(savedUser.getUsername(), savedUser.getPassword()));
    }

    @PostMapping(path = "login")
    public ResponseEntity<UUID> login(@RequestBody LoginMessage loginMessage) {
        Optional<LoginToken> token = userService.login(
            loginMessage.getUsername(), loginMessage.getPassword()
        );
        return token.map(loginToken -> ResponseEntity.ok(loginToken.getUuid())).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping(path = "logout")
    public ResponseEntity<UUID> logout(@RequestBody UUID token) {
        return userService.logout(token)
                .map(ResponseEntity::ok) // Token removed, return the user it belonged to
                .orElseGet(() -> ResponseEntity.notFound().build()); // Token not found
    }

    @GetMapping(path = "parcelsSentBy")
    public ResponseEntity<ArrayList<Parcel>> getParcelsSentBy(@RequestParam UUID token) {
        return userService.getParcelsSentBy(token)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(path = "parcelsSentTo")
    public ResponseEntity<ArrayList<Parcel>> getParcelsSentTo(@RequestParam UUID token) {
        return userService.getParcelsSentTo(token)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
