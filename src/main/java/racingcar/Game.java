package racingcar;

import java.util.List;

public class Game {
    RandomNumber randomNumber = new RandomNumber();
    Printer printer = new Printer();
    UserInput userInput = new UserInput();
    Validator validator = new Validator();
    Cars cars = new Cars();

    public void play() {
        List<String> carNames = userInput.inputCarName();
        validator.nameLengthvalidate(carNames);
        cars.addCar(carNames);

        String tryCount = userInput.inputTryCount();
        validator.tryCountvalidate(tryCount);
        int intTryCount = Integer.parseInt(tryCount);

        System.out.println("실행 결과");
        for (int i = 0; i < intTryCount; i++) {
            for (Car car : cars.getCars()) {
                car.move(randomNumber.randomNumberGenerator());
            }
            printer.printGame(cars.getCars());
        }

        printer.printWinner(cars.Winner());
    }

}
