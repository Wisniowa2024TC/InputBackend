package io.github.wisniowa2024tc.input.backend.services;

import io.github.wisniowa2024tc.input.backend.objects.Identified;
import io.github.wisniowa2024tc.input.backend.objects.LoginToken;
import io.github.wisniowa2024tc.input.backend.objects.Parcel;
import io.github.wisniowa2024tc.input.backend.objects.location.IntermediateLocation;
import io.github.wisniowa2024tc.input.backend.objects.user.ShopOwner;
import io.github.wisniowa2024tc.input.backend.objects.user.User;
import io.github.wisniowa2024tc.input.backend.repositories.*;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@Service
public class ShopOwnerService {
    @Autowired private UtilsService utilsService;

    public boolean makeShopOwner(UUID tokenID) {
        return utilsService.userFromToken(tokenID).map(user ->
            utilsService.shopOwnerRepo.save(
                new ShopOwner(user, null)
            )).isPresent();
    }



    public boolean changeDefaultIntermediateLocation(UUID tokenID, UUID location) {
        return utilsService.shopOwnerFromToken(tokenID).flatMap(
            shopOwner -> utilsService.iLocRepo.getIntermediateLocationByUuid(location).map(
            iLoc -> {
                shopOwner.setDefaultIntermediateLocation(iLoc);
                return true;
            }
        )).orElse(false);
    }

    public Optional<UUID> getDefaultIntermediateLocation(UUID tokenID) {
        return utilsService.shopOwnerFromToken(tokenID).flatMap(
            shopOwner -> Optional.ofNullable(shopOwner.getDefaultIntermediateLocation())
        ).map(Identified::getUuid);
    }
}
