package racingcar.model;

import racingcar.model.raceRule.RaceRule;

import java.util.List;
import java.util.stream.Collectors;

public class Race {

    private final List<Player> players;
    private final RaceRule raceRule;

    public Race(List<Player> players, RaceRule raceRule) {
        if (players == null || players.isEmpty()) {
            throw new IllegalArgumentException("참가할 플레이어가 존재하지 않습니다.");
        }
        this.players = players;
        this.raceRule = raceRule;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void playOneRound(int[] randNumbers) {
        for (int i = 0; i < players.size(); i++) {
            if (raceRule.isMove(randNumbers[i])) players.get(i).move();
        }
    }

    public List<Player> getWinners() {
        int max = players.stream().mapToInt(Player::getMoved).max().orElse(0);

        return players.stream()
                .filter(p -> p.getMoved() == max)
                .collect(Collectors.toList());
    }
}
