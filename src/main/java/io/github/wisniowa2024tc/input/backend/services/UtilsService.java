package io.github.wisniowa2024tc.input.backend.services;

import io.github.wisniowa2024tc.input.backend.objects.LoginToken;
import io.github.wisniowa2024tc.input.backend.objects.user.Client;
import io.github.wisniowa2024tc.input.backend.objects.user.Courier;
import io.github.wisniowa2024tc.input.backend.objects.user.ShopOwner;
import io.github.wisniowa2024tc.input.backend.objects.user.User;
import io.github.wisniowa2024tc.input.backend.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UtilsService {
	@Autowired public UserRepo userRepo;
	@Autowired public LoginTokenRepo loginTokenRepo;
	@Autowired public ParcelRepo parcelRepo;
	@Autowired public IntermediateLocationRepo iLocRepo;
	@Autowired public ClientRepo clientRepo;
	@Autowired public ShopOwnerRepo shopOwnerRepo;
	@Autowired public CourierRepo courierRepo;

	public boolean tokenValid(UUID tokenID) {
		return loginTokenRepo.getLoginTokenByUuid(tokenID).isPresent();
	}

	public Optional<User> userFromToken(UUID tokenID) {
		return loginTokenRepo.getLoginTokenByUuid(tokenID).map(LoginToken::getUser);
	}

	public Optional<Client> clientFromToken(UUID tokenID) {
		return userFromToken(tokenID).flatMap(
			user -> clientRepo.getClientByUser(user)
		);
	}

	public Optional<Courier> courierFromToken(UUID tokenID) {
		return userFromToken(tokenID).flatMap(
				user -> courierRepo.getCourierByUser(user)
		);
	}

	public Optional<ShopOwner> shopOwnerFromToken(UUID tokenID) {
		return userFromToken(tokenID).flatMap(
				user -> shopOwnerRepo.getShopOwnerByUser(user)
		);
	}
}
