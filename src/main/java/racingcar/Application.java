package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        String input = "pobi, woni, jun"; // TODO io handler 필요
        int tryCount = 5; // TODO io handler 필요

        List<String> names = CarNameManager.parse(input);
        List<Car> cars = names.stream()
                .map(Car::new)
                .toList();

        for(int i=0; i<tryCount; i++){
            RacingGame.race(cars); // 시도 횟수 1번동안 경주 상황 업데이트
        }

        List<Car> winnerCars = RacingGame.findWinners(cars);
        // TODO io handler 필요
    }
}
