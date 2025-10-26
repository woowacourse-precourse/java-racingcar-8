package racingcar.model;

import java.util.List;
import racingcar.util.RandomNumberGenerator;

public class RacingCars {
    private final List<RacingCar> racingCars;


    private RacingCars(List<RacingCar> racingCars) {
        this.racingCars = racingCars;
    }

    public static RacingCars from(List<String> splitText) {
        return new RacingCars(
                splitText.stream()
                        .map(RacingCar::from)
                        .toList());
    }

    public void oneRoundPlay() {
        racingCars.forEach(racingCar -> {
            int randomNumber = RandomNumberGenerator.generate();
            racingCar.move(randomNumber);
        });
    }

    public List<String> findWinner() {
        int maxPosition = racingCars.stream()
                .mapToInt(RacingCar::getPosition)
                .max()
                .orElseThrow(IllegalArgumentException::new);

        return racingCars.stream()
                .filter(racingCar -> racingCar.getPosition() == maxPosition)
                .map(RacingCar::getCarName)
                .toList();
    }
    public List<RacingCar> getRacingCars() {
        return racingCars;
    }
}
