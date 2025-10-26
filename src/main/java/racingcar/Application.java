package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;
import java.util.Objects;

public class Application {
    public static void main(String[] args) {
        ArrayList<String> carNames = getCarNames();
        Integer roundCount = getRoundCount();

        ArrayList<Car> cars = createCars(carNames, roundCount);

        moveCars(roundCount, cars);

        ArrayList<String> winners = getWinners(cars);
        announceWinners(winners);
    }

    private static ArrayList<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();
        String[] tokens = input.split(",");
        ArrayList<String> carNames = new ArrayList<>();
        for (String token : tokens) {
            carNames.add(validateCarName(token));
        }
        return carNames;
    }

    private static String validateCarName(String token) {
        String carName = token.strip();
        if (carName.length() > 5) {
            throw new IllegalArgumentException();
        }
        return carName;
    }

    private static Integer getRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = readLine();
        return Integer.valueOf(input);
    }

    private static ArrayList<Car> createCars(ArrayList<String> carNames, Integer roundCount) {
        ArrayList<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            Car car = new Car(carName, roundCount, 0);
            cars.add(car);
        }
        return cars;
    }

    private static void moveCars(Integer roundCount, ArrayList<Car> cars) {
        System.out.println("실행 결과");
        for (int i = 0; i < roundCount; i++) {
            for (Car car : cars) {
                car.move();
                car.printCarStatus();
            }
            System.out.println();
        }
    }

    private static ArrayList<String> getWinners(ArrayList<Car> cars) {
        Integer maxMovedDistance = getMaxMovedDistance(cars);
        return getCarsWithMaxMovedDistance(cars, maxMovedDistance);
    }

    private static Integer getMaxMovedDistance(ArrayList<Car> cars) {
        Integer maxMovedDistance = 0;
        for (Car car : cars) {
            if (car.getMovedDistance() > maxMovedDistance) {
                maxMovedDistance = car.getMovedDistance();
            }
        }
        return maxMovedDistance;
    }

    private static ArrayList<String> getCarsWithMaxMovedDistance(ArrayList<Car> cars, Integer maxMovedDistance) {
        ArrayList<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (Objects.equals(car.getMovedDistance(), maxMovedDistance)) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    private static void announceWinners(ArrayList<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
