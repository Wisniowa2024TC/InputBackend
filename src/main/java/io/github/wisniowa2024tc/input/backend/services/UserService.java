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
	@Autowired public UtilsService utilsService;

//    public User createUser(User user) { return userRepo.save(user); }

	public UUID register(
			String username, String password,
			Optional<String> fullName, Optional<String> phone) {
		return utilsService.userRepo.save(new User(
				username, password, fullName.orElse(null), phone.orElse(null)
		)).getUuid();
	}

	public Optional<UUID> login(String username, String password) {
		return utilsService.userRepo.getUserByUsername(username).flatMap(
				user -> !user.getPassword().equals(password) ? Optional.empty() :
						Optional.of(utilsService.loginTokenRepo.save(new LoginToken(user)))
		).map(LoginToken::getUuid);
	}

	public Optional<UUID> logout(UUID tokenID) {
		return utilsService.loginTokenRepo.getLoginTokenByUuid(tokenID).map(
				token -> {
					UUID user = token.getUser().getUuid();
					utilsService.loginTokenRepo.removeLoginTokenBy(tokenID);
					return user;
				}
		);
	}

	public boolean isClient(UUID tokenID) {
		return utilsService.clientFromToken(tokenID).isPresent();
	}

	public boolean isCourier(UUID tokenID) {
		return utilsService.courierFromToken(tokenID).isPresent();
	}

	public boolean isShopOwner(UUID tokenID) {
		return utilsService.shopOwnerFromToken(tokenID).isPresent();
	}

	public Optional<ArrayList<Parcel>> getParcelsSentTo(UUID tokenID) {
		return utilsService.clientFromToken(tokenID).map(
			client -> utilsService.parcelRepo.getAllBySentTo(client)
		);
	}

	public Optional<ArrayList<Parcel>> getParcelsSentBy(UUID tokenID) {
		return utilsService.shopOwnerFromToken(tokenID).map(
			shopOwner -> utilsService.parcelRepo.getAllBySentBy(shopOwner)
		);
	}

	public boolean changeFullName(UUID tokenID, String fullName) {
		return utilsService.userFromToken(tokenID).map(user -> {
			user.setFullName(fullName); return true;
		}).orElse(false);
	}

	public boolean changePhone(UUID tokenID, String phone) {
		return utilsService.userFromToken(tokenID).map(user -> {
			user.setPhone(phone); return true;
		}).orElse(false);
	}
}
