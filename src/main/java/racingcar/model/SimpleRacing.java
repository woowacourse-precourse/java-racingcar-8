package racingcar.model;

import java.util.List;
import java.util.stream.Collectors;

public class SimpleRacing extends Racing {

    public SimpleRacing(
            List<RacingCar> racingCarList,
            Integer totalLap
    ) {
        super(racingCarList, totalLap);
    }

    public void run() {
        racingCarList.stream()
                .filter(RacingCar::canMove)
                .forEach(RacingCar::move);
    }

    public String determineWinner() {
        int maxPosition = racingCarList.stream()
                .mapToInt(RacingCar::getPosition)
                .max()
                .orElse(0);

        return racingCarList.stream()
                .filter(racingCar -> racingCar.getPosition() == maxPosition)
                .map(RacingCar::getCarName)
                .collect(Collectors.joining(", "));
    }

}
