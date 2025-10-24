package racingcar.domain;

import racingcar.domain.dto.CarStatusDto;
import racingcar.domain.number.NumberGenerator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RacingCars {

    private final List<RacingCar> racingCars;

    private final NumberGenerator numberGenerator;

    public RacingCars(List<String> carNames, NumberGenerator numberGenerator) {
        validateDuplicates(carNames);
        this.racingCars = carNames.stream()
                .map(RacingCar::new)
                .toList();

        this.numberGenerator = numberGenerator;
    }

    private void validateDuplicates(List<String> carNames) {
        Set<String> checkUnique = new HashSet<>(carNames);
        if (checkUnique.size() != carNames.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복을 허용하지 않습니다");
        }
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
