package racingcar.domain;

import java.util.List;

import static racingcar.view.OutputView.printRaceProgress;
import static racingcar.view.OutputView.printWinner;

public class RacingGame {

    private final int gameRound;

    public RacingGame(int gameTime) {
        this.gameRound = gameTime;
    }

    public void start(List<Car> carList) {
        for(int i = 0; i< this.gameRound; i++){
            carList.forEach(Car::createRandomNumber);

            printRaceProgress(carList);
        }
        Winner winnerList = new Winner();
        winnerList.winnerCarNameList(carList);

        printWinner(winnerList.getCarNameList());
    }
}
