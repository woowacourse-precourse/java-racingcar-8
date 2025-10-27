package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingRoundResult {
    private final List<RacingRoundInfo> racingRoundInfos;

    private RacingRoundResult(List<RacingRoundInfo> racingRoundInfos) {
        this.racingRoundInfos = List.copyOf(racingRoundInfos);
    }

    public static RacingRoundResult from(Car[] cars) {
        List<RacingRoundInfo> infos = new ArrayList<>();
        for (Car car : cars) {
            infos.add(new RacingRoundInfo(car.getName(), car.getCurrentPosition()));
        }
        return new RacingRoundResult(infos);
    }

    public List<RacingRoundInfo> getRacingRoundInfos() {
        return racingRoundInfos;
    }

    public record RacingRoundInfo(String name, int position) {}

}
