package io.github.wisniowa2024tc.input.backend.rest;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import io.github.wisniowa2024tc.input.backend.objects.LoginToken;
import io.github.wisniowa2024tc.input.backend.objects.Parcel;
import io.github.wisniowa2024tc.input.backend.objects.User;
import io.github.wisniowa2024tc.input.backend.rest.messages.*;
import io.github.wisniowa2024tc.input.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.error.ErrorMvcAutoConfiguration;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    public static final String TOKEN_NOT_FOUND = "Token not found";
    public static final String LOCATION_NOT_FOUND = "Location not found";
    @Autowired private UserService userService;

    @PostMapping(path = "register")
    public ResponseEntity<UUID> register(@RequestBody RegisterMessage user) {
        User savedUser = userService.createUser(new User(
                user.getUsername(), user.getPassword(), user.getFullName(), user.getPhone(), null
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

    @GetMapping("get/user_info")
    public ResponseEntity<UserInfoMessage> getUserInfo(@RequestParam UUID token) {
        return userService.getUserFromToken(token).map(user -> ResponseEntity.ok(
            new UserInfoMessage(user.getUsername(),
                user.getFullName(),
                user.getPhone(),
                    Optional.ofNullable(user.getDefaultSendingLocation()).map(Identified::getUuid).orElse(null)
                )
        )).orElseGet(() -> ResponseEntity.of(
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, TOKEN_NOT_FOUND)
        ).build());
    }

    @GetMapping(path = "get/parcels_sent_by")
    public ResponseEntity<ArrayList<Parcel>> getParcelsSentBy(@RequestParam UUID token) {
        return userService.getParcelsSentBy(token)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(path = "get/parcels_sent_to")
    public ResponseEntity<ArrayList<Parcel>> getParcelsSentTo(@RequestParam UUID token) {
        return userService.getParcelsSentTo(token)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping(path = "change/full_name")
    public ResponseEntity<String> changeFullName(@RequestBody ChangeFullNameMessage message) {
        if (userService.changeFullName(message.getToken(), message.getFullName()))
            return ResponseEntity.ok("Full name changed");
        return ResponseEntity.of(
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, TOKEN_NOT_FOUND)
        ).build();
    }

    @PostMapping(path = "change/phone")
    public ResponseEntity<String> changePhone(@RequestBody ChangePhoneMessage message) {
        if (userService.changePhone(message.getToken(), message.getPhone()))
            return ResponseEntity.ok("Phone changed");
        return ResponseEntity.of(
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, TOKEN_NOT_FOUND)
        ).build();
    }

    @PostMapping(path = "change/default_send_loc")
    public ResponseEntity<String> changeDefLoc(@RequestBody ChangeDefaultSendingLocationMessage message) {
        return switch (userService.changeDefSendLoc(message.getToken(), message.getDefaultSendingLocation())) {
            case 0 -> ResponseEntity.ok("Default sending location changed");
            case 1 -> ResponseEntity.of(
                    ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, TOKEN_NOT_FOUND)
            ).build();
            case 2 -> ResponseEntity.of(
                    ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, LOCATION_NOT_FOUND)
            ).build();
            default -> ResponseEntity.internalServerError().build();
        };
    }
}
