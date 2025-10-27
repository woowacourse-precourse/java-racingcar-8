package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.util.InputParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingGameController {
    private final InputView inputView;
    private final InputParser inputParser;
    private final OutputView outputView;

    public RacingGameController(InputView inputView, InputParser inputParser, OutputView outputView){
        this.inputView = inputView;
        this.inputParser = inputParser;
        this.outputView = outputView;
    }

    public void run(){
        String carNamesInput = inputView.getCarNames();
        int attempts = inputView.getAttempts();

        String [] carNames = inputParser.parseCarNames(carNamesInput);

        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(Car.from(name));
        }

        Cars cars = new Cars(carList);

        outputView.printPhrase();

        for (int i=0; i<attempts; i++){
            cars.moveAllCars();
            cars.printAllLocation();
        }

        List<String> winners = cars.getWinners();
        outputView.printWinners(winners);
    }

}
