package racingcar.service;

import java.util.List;
import racingcar.domain.RacingGame;
import racingcar.domain.Car;
import java.util.ArrayList;

public class RacingService {

    public RacingGame createRacingGame(List<String> carNames, int attempts) {
        return new RacingGame(carNames, attempts);
    }

    public void playRacingGame(RacingGame racingGame) {
        racingGame.playGame();
    }

    public List<Car> getWinners(RacingGame racingGame) {
        List<Car> cars = racingGame.getCars();
        int maxPosition = 0;
        for(Car car : cars){
            if(car.getPosition() > maxPosition){
                maxPosition = car.getPosition();
            }
        }
        List<Car> winners = new ArrayList<>();
        for(Car car : cars){
            if(car.getPosition() == maxPosition){
                winners.add(car);
            }
        }
        return winners;
    }

    public void printWinners(List<Car> winners) {
        System.out.print("최종 우승자 : ");
        for (int i = 0; i < winners.size(); i++) {
            System.out.print(winners.get(i).getName());
            if (i < winners.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
