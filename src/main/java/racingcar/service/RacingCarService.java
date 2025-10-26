package racingcar.service;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Player;

public class RacingCarService {
    private List<Player> players;

    public RacingCarService(List<String> names) {
        this.players = names.stream()
                .map(Player::new)
                .collect(Collectors.toList());
    }

    public List<Player> playRound() {
        players.forEach(Player::move);
        return players;
    }

    public List<String> getWinners() {
        int maxPosition = getMaxPosition();
        return players.stream()
                .filter(player -> player.getPosition() == maxPosition)
                .map(Player::getName)
                .collect(Collectors.toList());
    }

    private int getMaxPosition() {
        int maxPosition = 0;
        for (Player player : players) {
            if (player.getPosition() > maxPosition) {
                maxPosition = player.getPosition();
            }
        }
        return maxPosition;
    }
}
