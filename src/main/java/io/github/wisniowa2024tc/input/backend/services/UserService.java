package io.github.wisniowa2024tc.input.backend.services;

import io.github.wisniowa2024tc.input.backend.objects.LoginToken;
import io.github.wisniowa2024tc.input.backend.objects.Parcel;
import io.github.wisniowa2024tc.input.backend.objects.user.Client;
import io.github.wisniowa2024tc.input.backend.objects.user.User;
import io.github.wisniowa2024tc.input.backend.objects.location.IntermediateLocation;
import io.github.wisniowa2024tc.input.backend.repositories.*;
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
    @Autowired private IntermediateLocationRepo iLocRepo;
    @Autowired private ClientRepo clientRepo;
    @Autowired private ShopOwnerRepo shopOwnerRepo;
    @Autowired private CourierRepo courierRepo;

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

    public Optional<User> getUserFromToken(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).map(LoginToken::getUser);
    }

    public boolean tokenValid(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).isPresent();
    }

    public boolean isClient(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).map(
            token -> clientRepo.getClientByUser(token.getUser())
        ).isPresent();
    }

    public boolean isCourier(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).map(
            token -> courierRepo.getCourierByUser(token.getUser())
        ).isPresent();
    }

    public boolean isShopOwner(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).map(
            token -> shopOwnerRepo.getShopOwnerByUser(token.getUser())
        ).isPresent();
    }

    public Optional<ArrayList<Parcel>> getParcelsSentTo(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).flatMap(
                token -> clientRepo.getClientByUser(token.getUser()).map(
                client -> parcelRepo.getAllBySentTo(client)
            ));
    }

    public Optional<ArrayList<Parcel>> getParcelsSentBy(UUID tokenID) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).flatMap(
                token -> shopOwnerRepo.getShopOwnerByUser(token.getUser()).map(
                shopOwner -> parcelRepo.getAllBySentBy(shopOwner)
            ));
    }

    public boolean changeFullName(UUID tokenID, String fullName) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).map(
                token -> { token.getUser().setFullName(fullName); return true; }
        ).orElse(false);
    }

    public boolean changePhone(UUID tokenID, String phone) {
        return loginTokenRepo.getLoginTokenByUuid(tokenID).map(
                token -> { token.getUser().setPhone(phone); return true; }
        ).orElse(false);
    }
}
