package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.util.CarNameSplitValidator;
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
        String validatedReadLine = getSplitValidatedString();
        List<Car> carsList = splitReadLinIntoList(validatedReadLine);
        cars = new Cars(carsList);
    }

    private String getSplitValidatedString() {
        output.printCarNamesInputMessage();
        String readLine = Console.readLine();
        CarNameSplitValidator.validate(readLine);
        return readLine;
    }

    private List<Car> splitReadLinIntoList(String validatedReadLine) {
        String[] carNames = validatedReadLine.split(NAME_SEPARATOR_STRING);
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name));
        }
        return carList;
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
        String validatedRoundNumber = getValidatedRoundNumber();
        try {
            roundNumber = Integer.parseInt(validatedRoundNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(EXCEPTION_INT_RANGE);
        }
    }

    private String getValidatedRoundNumber() {
        output.printRoundNumberInputMessage();
        String readLine = Console.readLine();
        RoundNumberValidator.validate(readLine);
        return readLine;
    }

    public List<Car> compareWinner(List<Car> cars) {
        int maxScore = cars.stream().mapToInt(car -> car.getPosition()).max().orElse(NOT_FOUND_SCORE);
        List<Car> winnerList = cars.stream().filter(car -> car.getPosition() == maxScore).toList();
        return winnerList;
    }
}
