package racingcar.application;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.application.dto.CarStatusDto;
import racingcar.application.dto.RaceResultDto;
import racingcar.domain.entity.Cars;
import racingcar.domain.policy.MoveStrategy;
import racingcar.util.Validator;

public class RacingGameService {

    public RaceResultDto run(List<String> names, int rounds, MoveStrategy strategy) {
        Validator.validateNames(names);
        Validator.validateRounds(rounds);
        Validator.validateStrategy(strategy);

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
