package racingcar.model;

import racingcar.model.raceRule.RaceRule;

import java.util.List;
import java.util.stream.Collectors;

public class Race {

    private final List<Player> players;
    private final RaceRule raceRule;
    private List<Player> winners;

    public Race(List<Player> players, RaceRule raceRule) {
        if (players == null || players.isEmpty()) {
            throw new IllegalArgumentException("players must not be empty");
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

    public void setWinners() {
        int max = players.stream().mapToInt(Player::getMoved).max().orElse(0);

        winners = players.stream()
                .filter(p -> p.getMoved() == max)
                .collect(Collectors.toList());
    }

    public List<Player> getWinners() {
        return winners;
    }
}
