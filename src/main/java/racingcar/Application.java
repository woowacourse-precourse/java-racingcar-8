package racingcar;

import camp.nextstep.edu.missionutils.Console;
import domain.Car;
import domain.CarDisplay;
import domain.WinnerDisplay;
import validator.InputValidator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String userInput = Console.readLine();
        InputValidator.validateUserInput(userInput);

        Car[] cars = initCar(userInput);

        int tryCount = Integer.parseInt(Console.readLine());

        for (int i = 0; i < tryCount; i++) {
            moveCars(cars);
        }

        WinnerDisplay.displayWinner(cars);
    }

    private static Car[] initCar(String userInput) {
        String[] userNames = userInput.split(",");
        Car[] cars = new Car[userNames.length];

        for (int i = 0; i < userNames.length; i++) {
            cars[i] = new Car(userNames[i], 0);
        }

        return cars;
    }

    private static void moveCars(Car[] cars) {
        for (int i = 0; i < cars.length; i++) {
            cars[i].move();
            CarDisplay.display(cars[i]);
        }
        System.out.println();
    }
}
