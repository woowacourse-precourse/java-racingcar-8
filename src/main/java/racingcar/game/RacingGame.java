package racingcar.game;

import racingcar.domain.Cars;
import racingcar.dto.RoundResultDto;
import racingcar.util.RandomNumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final RandomNumberGenerator randomNumberGenerator;

    public RacingGame(Cars cars, RandomNumberGenerator randomNumberGenerator) {
        this.cars = cars;
        this.randomNumberGenerator = randomNumberGenerator;
    }

    public List<RoundResultDto> go(int tryCount) {
        List<RoundResultDto> results = new ArrayList<>();
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(randomNumberGenerator);
            results.add(RoundResultDto.from(cars));
        }
        return results;
    }
}
