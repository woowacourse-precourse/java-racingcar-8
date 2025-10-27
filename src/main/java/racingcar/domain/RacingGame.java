package racingcar.domain;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.stream.Collectors;

public class RacingGame {
    private final List<Car> cars;
    private int roundCount;

    public RacingGame(List<Car> cars, int roundCount) {
        this.cars = cars;
        this.roundCount = roundCount;
    }

//    public void play() {
//        for (int i = 0; i < roundCount; i++) {
//            playRound();
//        }
//    }
    public void playRound(){
        cars.forEach(car -> {
            car.move(Randoms.pickNumberInRange(0, 9));
        });
    }

    public List<String> getWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Car> getCars(){
        return cars;
    }

}
