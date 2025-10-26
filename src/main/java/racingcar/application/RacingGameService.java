package racingcar.application;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.application.dto.CarStatusDto;
import racingcar.application.dto.RaceResultDto;
import racingcar.domain.entity.Cars;
import racingcar.domain.policy.MoveStrategy;

public class RacingGameService {

    public RaceResultDto run(List<String> names, int rounds, MoveStrategy strategy) {
        if (rounds < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        if (strategy == null) {
            throw new IllegalArgumentException("이동 전략이 필요합니다.");
        }

        Cars cars = new Cars(names);
        List<List<CarStatusDto>> roundsStatus = new ArrayList<>();

        for (int i = 0; i < rounds; i++) {
            cars.moveAll(strategy);
            List<CarStatusDto> snapshot = cars.asUnmodifiableList().stream()
                .map(car -> new CarStatusDto(car.getName(), car.getPosition()))
                .collect(Collectors.toList());
            roundsStatus.add(snapshot);
        }

        List<String> winners = cars.winners();
        return new RaceResultDto(roundsStatus, winners);
    }
}
