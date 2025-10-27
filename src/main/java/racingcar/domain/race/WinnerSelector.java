package racingcar.domain.race;

import java.util.List;
import java.util.stream.Collectors;

public class WinnerSelector {

    public List<String> selectWinners(RaceResult result) {
        List<RaceResult.CarSnapshot> finalShot = result.finalSnapshot();
        if (finalShot.isEmpty()) return List.of();

        int maxPosition = maxPosition(finalShot);
        return winnersAt(finalShot, maxPosition);
    }

    private int maxPosition(List<RaceResult.CarSnapshot> snapshots) {
        return snapshots.stream()
                .mapToInt(RaceResult.CarSnapshot::position)
                .max()
                .orElse(0);
    }

    private List<String> winnersAt(List<RaceResult.CarSnapshot> snapshots, int maxPosition) {
        return snapshots.stream()
                .filter(s -> s.position() == maxPosition)
                .map(RaceResult.CarSnapshot::name)
                .collect(Collectors.toList());
    }
}
