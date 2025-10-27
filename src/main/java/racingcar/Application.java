package racingcar;

import camp.nextstep.edu.missionutils.Console;
import domain.Car;
import domain.CarDisplay;
import java.util.ArrayList;
import java.util.List;
import validator.InputValidator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String userInput = Console.readLine();
        InputValidator.validateUserInput(userInput);

        String[] userNames = userInput.split(",");
        Car[] cars = new Car[userNames.length];

        for (int i = 0; i < userNames.length; i++) {
            cars[i] = new Car(userNames[i], 0);
        }

        int tryCount = Integer.parseInt(Console.readLine());

        for (int i = 0; i < tryCount; i++) {
            moveCars(cars);
            System.out.println();
        }

        displayWinner(cars);
    }

    private static void displayWinner(Car[] cars) {
        List<Car> winnerList = new ArrayList<>();
        int maxScore = 0;

        for (Car car : cars) {
            if (car.getMoveCount() > maxScore) {
                maxScore = car.getMoveCount();
            }
        }

        for (Car car : cars) {
            if (car.getMoveCount() == maxScore) {
                winnerList.add(car);
            }
        }

        System.out.println("최종 우승자 : " + getWinnerString(winnerList));
    }

    private static String getWinnerString(List<Car> winnerList) {
        StringBuilder winnerString = new StringBuilder();

        for (int i = 0; i < winnerList.size(); i++) {
            if (i != winnerList.size() - 1) {
                winnerString.append(winnerList.get(i).getName() + ", ");
            } else {
                winnerString.append(winnerList.get(i).getName());
            }
        }

        return winnerString.toString();
    }

    private static void moveCars(Car[] cars) {
        for (int i = 0; i < cars.length; i++) {
            cars[i].move();
            CarDisplay.display(cars[i]);
        }
    }
}
