package racingcar;

import camp.nextstep.edu.missionutils.Console;
import controller.RaceController;
import domain.Cars;
import domain.Car;
import domain.InputValidator;
import domain.RandomMoveStrategy;
import view.View;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        View.carNameInputView();
        String[] carNames = Console.readLine().split(",");
        View.roundInputView();
        String round = Console.readLine();
        try{
            for(String name : carNames){
                InputValidator.validateCarName(name);
            }
            InputValidator.validateRoundValue(round);

            Cars cars = new Cars(carNames, new RandomMoveStrategy());
            final RaceController raceController = new RaceController(cars, Integer.parseInt(round));
            System.out.println("실행결과");
            raceController.start();
            List<Car> winners =raceController.checkWinner();
            View.winnerOutputView(winners);
        }catch(IllegalArgumentException err) {
            System.out.println(err.getMessage());
            throw err;
        }
    }
}
