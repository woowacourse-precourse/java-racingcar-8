package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.service.RoundService;
import racingcar.util.CarNameSplitValidator;
import racingcar.util.RandomNumberImpl;
import racingcar.util.RoundNumberValidator;
import racingcar.view.Output;

import java.util.ArrayList;
import java.util.List;

import static racingcar.constant.Constant.EXCEPTION_INT_RANGE;
import static racingcar.constant.Constant.NAME_SEPARATOR_STRING;

public class GameController {
    private static final int NOT_FOUND_SCORE = -1;
    private final Output output;
    private Cars cars;
    private int roundNumber = 0;

    public GameController() {
        this.output = new Output();
    }

    public void start(){
        createCars();
        createRoundNumber();
        play();
        end();
    }

    private void createCars(){
        output.printCarNamesInputMessage();
        String readLine = Console.readLine();
        CarNameSplitValidator.validate(readLine);

        String[] carNames = readLine.split(NAME_SEPARATOR_STRING);
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name));
        }
        cars = new Cars(carList);
    }

    private void play(){
        int currentRound = 0;
        output.printStartRoundMessage();
        while (currentRound < roundNumber) {
            cars.playOneRound();
            cars.printRoundResult();
            currentRound++;
        }
    }

    private void end(){
        List<Car> winners = cars.compareWinner();
        output.printGameResult(winners);
    }

    private void createRoundNumber() {
        output.printRoundNumberInputMessage();
        String readLine = Console.readLine();
        RoundNumberValidator.validate(readLine);
        try {
            roundNumber = Integer.parseInt(readLine);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(EXCEPTION_INT_RANGE);
        }
    }

    public List<Car> compareWinner(List<Car> cars) {
        int maxScore = cars.stream().mapToInt(car -> car.getPosition()).max().orElse(NOT_FOUND_SCORE);
        List<Car> winnerList = cars.stream().filter(car -> car.getPosition() == maxScore).toList();
        return winnerList;
    }
}
