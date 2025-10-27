package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.Player;
import racingcar.model.Race;
import racingcar.model.dto.RaceResult;
import racingcar.model.dto.RaceSnapshotDTO;
import racingcar.model.raceRule.RaceRule;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RaceService {

    private final RaceRule raceRule;

    public RaceService(RaceRule raceRule) {
        this.raceRule = raceRule;
    }

    public RaceResult race(String rawPlayersName, int attempts) {
        List<Player> players = splitRawNames(rawPlayersName);
        Race race = new Race(players, raceRule);

        List<List<RaceSnapshotDTO>> roundSnapshots = new ArrayList<>();

        for (int i = 0; i < attempts; i++) {
            race.playOneRound(getRandNumberList(players.size()));

            List<RaceSnapshotDTO> roundSnapshot = race.getPlayers().stream()
                    .map(p -> new RaceSnapshotDTO(p.getName(), p.getMoved()))
                    .toList();

            roundSnapshots.add(roundSnapshot);
        }

        List<RaceSnapshotDTO> winners = race.getWinners().stream()
                .map(p -> new RaceSnapshotDTO(p.getName(), p.getMoved()))
                .toList();

        return new RaceResult(roundSnapshots, winners);
    }

    private List<Player> splitRawNames(String rawPlayersName) {
        String[] names = rawPlayersName.split(",");

        return Arrays.stream(names)
                .map(p -> new Player(p, 0))
                .toList();
    }

    private int[] getRandNumberList(int length) {
        int[] numbers = new int[length];

        for (int i = 0; i < length; i++) {
            numbers[i] = Randoms.pickNumberInRange(0, 9);
        }

        return numbers;
    }
}