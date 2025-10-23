package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) throws IllegalArgumentException {

        System.out.println("누가 게임을 하나요? 공백 없이 쉼표로 구분하여 각 이름을 5자 이내로 입력해 주세요.");
        String players = Console.readLine();
        System.out.println("몇번의 이동을 할까요? 양의 정수로 입력해 주세요.");
        int moveCount = Integer.parseInt(Console.readLine());

        List<String> parsedUser = parseUserInput(players);
        List<Car> cars = new ArrayList<>();

        for (String s : parsedUser) { // car instanciate
            cars.add(new Car(s));
        }

        System.out.println("\n실행결과");
        for (int i = 0; i < moveCount; i++) { // do race
            race(cars);
            printMiddleResult(cars);
        }

        List<String> result = getResult(cars);

        System.out.print("최종 우승자 : " + result.getFirst());

        for (int i = 1; i < result.size(); i++) {
            System.out.print("," + result.get(i));
        }
    }

    public static List<String> parseUserInput(String players) throws IllegalArgumentException {

        List<String> parsedPlayers = Arrays.asList(players.split(","));

        return parsedPlayers;
    }

    public static void race(List<Car> cars) {

        for (Car car : cars) {
            car.go();
        }
    }

    public static void printMiddleResult(List<Car> cars) {

        for (Car car : cars) {
            car.printStatus();
        }
        System.out.println();
    }

    public static List<String> getResult(List<Car> cars) {
        int maxPosition = -1;
        List<String> result = new ArrayList<>();

        for (Car car : cars) {
            if (maxPosition < car.position) {
                maxPosition = car.position;
            }
        }

        for (Car car : cars) {
            if (car.position == maxPosition) {
                result.add(car.driver);
            }
        }

        return result;
    }
}
