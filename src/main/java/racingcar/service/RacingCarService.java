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
}
