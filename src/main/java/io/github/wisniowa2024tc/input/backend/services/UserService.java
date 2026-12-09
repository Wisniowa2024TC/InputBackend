package io.github.wisniowa2024tc.input.backend.services;

import io.github.wisniowa2024tc.input.backend.objects.LoginToken;
import io.github.wisniowa2024tc.input.backend.objects.Parcel;
import io.github.wisniowa2024tc.input.backend.objects.User;
import io.github.wisniowa2024tc.input.backend.repositories.LoginTokenRepo;
import io.github.wisniowa2024tc.input.backend.repositories.ParcelRepo;
import io.github.wisniowa2024tc.input.backend.repositories.UserRepo;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    @Autowired private UserRepo userRepo;
    @Autowired private LoginTokenRepo loginTokenRepo;
    @Autowired private ParcelRepo parcelRepo;

    public User createUser(User user) { return userRepo.save(user); }

    public Optional<LoginToken> login(String username, String password) {
        Optional<User> user = userRepo.getUserByUsername(username);
        if (user.isEmpty()) return Optional.empty();
        if (!password.equals(user.get().getPassword())) return Optional.empty();
        return Optional.of(loginTokenRepo.save(new LoginToken(user.get())));
    }

    public void testSetup() {
        val user = userRepo.save(new User("uczen1", "qazwsx"));
    }

    public Optional<UUID> logout(UUID token) {
        Optional<LoginToken> ref = loginTokenRepo.getLoginTokenByUuid(token);
        return ref.map(loginToken -> {
            UUID user = loginToken.getUser().getUuid();
            loginTokenRepo.removeLoginTokenBy(token);
            return user;
        });
    }

    public Optional<ArrayList<Parcel>> getParcelsSentTo(UUID tokenID) {
        Optional<LoginToken> token = loginTokenRepo.getLoginTokenByUuid(tokenID);
        if (token.isEmpty()) return Optional.empty();
        User user = token.get().getUser();
        return Optional.of(parcelRepo.getAllBySentTo(user));
    }

    public Optional<ArrayList<Parcel>> getParcelsSentBy(UUID tokenID) {
        Optional<LoginToken> token = loginTokenRepo.getLoginTokenByUuid(tokenID);
        if (token.isEmpty()) return Optional.empty();
        User user = token.get().getUser();
        return Optional.of(parcelRepo.getAllBySentBy(user));
    }
}
