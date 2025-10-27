package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.model.CarNameParser;
import racingcar.model.RaceNumber;
import racingcar.model.RacingCars;
import racingcar.model.RandomNumberMaker;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {

    private InputView inputView = new InputView();
    private OutputView outputView = new OutputView();
    private CarNameParser carNameParser = new CarNameParser();
    private RandomNumberMaker randomNumberMaker = new RandomNumberMaker();

    public void run() {
        String inputName = inputView.readNameInput();
        List<String> parsedNameList = carNameParser.parse(inputName);
        RacingCars racingCars = new RacingCars(parsedNameList);

        String inputNumber = inputView.readRaceNumberInput();
        RaceNumber raceNumber = new RaceNumber(inputNumber);

        outputView.printResultText();
        for (int i = 0; i < raceNumber.getRaceNumber(); i++) {
            racingCars.playRound(randomNumberMaker);
            outputView.printRoundStatus(racingCars.getCarList());
        }

        List<Car> winners = racingCars.winner();
        outputView.printWinnerNames(winners);
    }

}
