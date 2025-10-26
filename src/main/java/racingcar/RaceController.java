package racingcar;

import java.util.Arrays;
import java.util.List;

public class RaceController {

    private final Cars cars;
    private final int raceReps;

    public RaceController(String carNames, int raceReps) {
        if (raceReps < 1) {
            throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
        }
        this.raceReps = raceReps;
        this.cars = new Cars(Arrays.stream(carNames.split(","))
                .map(Car::new)
                .toList());
    }

    public void race() {
        for (int i = 0; i < raceReps; i++) {
            cars.moveCars();
            cars.printCars();
        }
    }

    public void printWinners() {
        int longest = cars.getLongestDistance();
        List<String> winners = cars.getWinners(longest);

        System.out.println("최종 우승자 : " + String.join(",", winners));
    }
}
