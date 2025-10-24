package racingcar.domain;

import racingcar.domain.dto.CarStatusDto;
import racingcar.domain.number.NumberGenerator;

import java.util.List;

public class RacingCars {

    private final List<RacingCar> racingCars;

    private final NumberGenerator numberGenerator;

    public RacingCars(List<RacingCar> racingCars, NumberGenerator numberGenerator) {
        this.racingCars = List.copyOf(racingCars);
        this.numberGenerator = numberGenerator;
    }

    public void moveAll() {
        racingCars.stream()
                .forEach(racingCar -> racingCar.move(numberGenerator.generateNumber()));
    }

    public List<CarStatusDto> getAllCarStatusDto() {
        return racingCars.stream()
                .map(RacingCar::getCarStatusDto)
                .toList();
    }
}
