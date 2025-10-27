package racingcar;

import racingcar.domain.Attempts;
import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;


public class RacingCarGame {

    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;

    public RacingCarGame(InputView inputView, OutputView outputView, InputParser inputParser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
    }

    public void run(){
        String[] carsName = inputParser.parseCarNames(inputView.readCarNames());
        Cars cars = Cars.from(carsName);

        Attempts attempts = Attempts.of(inputView.readAttempts());

        runRounds(attempts, cars, outputView);
        printWinners(cars, outputView);
    }


    private void runRounds(Attempts attempts, Cars cars, OutputView outputView) {
        for(int i = 0; i < attempts.toInt(); i++){
            cars.playSingleRound();
            printRound(cars, outputView);
        }
    }

    private void printRound(Cars cars, OutputView outputView) {
        outputView.printRoundHeader();
        List<String> carStatuses = cars.getCarStatuses();
        for (String status : carStatuses) {
            outputView.printCarStatus(status);
        }
        outputView.printBlankLine();
    }

    private void printWinners(Cars cars, OutputView outputView) {
        List<String> winnerList = cars.getWinnerNames();

        String winners =  "최종 우승자 : " +String.join(",",winnerList);

        outputView.printWinners(winners);
    }
}
