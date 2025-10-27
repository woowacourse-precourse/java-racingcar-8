package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        String input = IoHandler.getCarNames();
        int tryCount = IoHandler.getTryCount();

        if(tryCount<=0){
            throw new IllegalArgumentException("시도 횟수가 0회 이하입니다.");
        }
        if(tryCount>100){
            throw new IllegalArgumentException("시도 횟수가 100회 초과입니다.");
        }

        IoHandler.startRace();

        List<String> names = CarNameManager.parse(input);
        List<Car> cars = names.stream()
                .map(Car::new)
                .toList();

        for(int i=0; i<tryCount; i++){
            RacingGame.race(cars); // 시도 횟수 1번동안 경주 상황 업데이트
        }

        List<Car> winnerCars = RacingGame.findWinners(cars);
        IoHandler.printWinners(winnerCars);
    }
}
