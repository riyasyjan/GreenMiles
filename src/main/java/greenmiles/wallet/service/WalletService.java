package greenmiles.wallet.service;

import greenmiles.dto.WalletResponse;
import greenmiles.user.entity.User;
import greenmiles.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WalletService {

    @Autowired
    private UserService userService;

    public WalletResponse getWallet(Long userId) {

        User user = userService.getUserById(userId);

        int points = user.getGreenPoints() == null ? 0 : user.getGreenPoints();

        String badge;
        int nextBadge;

        if (points < 100) {
            badge = "🌱 Green Beginner";
            nextBadge = 100;
        } else if (points < 300) {
            badge = "🌿 Eco Saver";
            nextBadge = 300;
        } else if (points < 600) {
            badge = "🌳 Green Hero";
            nextBadge = 600;
        } else if (points < 1000) {
            badge = "🌍 Earth Protector";
            nextBadge = 1000;
        } else {
            badge = "👑 Green Champion";
            nextBadge = points;
        }

        return new WalletResponse(
                user.getName(),
                points,
                badge,
                nextBadge
        );
    }
}