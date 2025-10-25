package racingcar.domain;

import racingcar.domain.dto.CarStatusDto;
import racingcar.domain.number.NumberGenerator;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class RacingCars {

    private final List<RacingCar> racingCars;

    public RacingCars(List<String> carNames) {
        validateDuplicates(carNames);
        this.racingCars = carNames.stream()
                .map(RacingCar::new)
                .toList();
    }

    private void validateDuplicates(List<String> carNames) {
        Set<String> checkUnique = new HashSet<>(carNames);
        if (checkUnique.size() != carNames.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복을 허용하지 않습니다");
        }
    }

    public void moveAll(NumberGenerator numberGenerator) {
        racingCars.stream()
                .forEach(racingCar -> racingCar.move(numberGenerator.generateNumber()));
    }

    public List<String> findWinnersNames() {
        Position winnerPosition = racingCars.stream()
                .max(RacingCar::compareTo)
                .map(RacingCar::getPosition)
                .orElse(new Position(0));

        return racingCars.stream()
                .filter(car -> car.isSamePosition(winnerPosition))
                .map(RacingCar::getName)
                .toList();
    }

    public List<CarStatusDto> getAllCarStatusDto() {
        return racingCars.stream()
                .map(RacingCar::getCarStatusDto)
                .toList();
    }
}
