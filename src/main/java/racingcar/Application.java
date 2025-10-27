package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        List<Car> cars = getCarsFromUser();
        int tryNum = getTryCountFromUser();

        System.out.println("실행 결과");

        for (int i = 0; i < tryNum; i++) {
            for(Car car : cars) {
                moveRandFront(car);
            }
            printThisTurn(cars);
        }

        List<String> winners = getWinnerNames(cars);

        System.out.print("최종 우승자 : " + String.join(", ", winners));
    }

    private static List<Car> getCarsFromUser() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,), 기준으로 구분)");
        String carNames = Console.readLine();

        String[] carNamesArray = carNames.split(",");
        List<Car> cars = new ArrayList<>();

        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        for(String name : carNamesArray) {
            cars.add(new Car(name));
        }

        return cars;
    }

    private static int getTryCountFromUser() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCount = Console.readLine();
        int tryNum;

        try {
            tryNum = Integer.parseInt(tryCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자로만 입력해야 합니다.");
        }

        if (tryNum <= 0) {
            throw new IllegalArgumentException("1 이상의 양수만 입력할 수 있습니다.");
        }

        return tryNum;
    }

    public static void moveRandFront(Car car) {
        int random = Randoms.pickNumberInRange(0, 9);

        if (random >= 4) {
            car.moveFront();
        }
    }

    public static void printThisTurn(List<Car> cars) {
        for (Car car : cars) {
            System.out.print(car.getName() + " : ");

            for (int i = 0; i < car.getCount(); i++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static List<String> getWinnerNames(List<Car> cars) {
        int maxCount = 0;
        for (Car car : cars) {
            if (car.getCount() > maxCount) {
                maxCount = car.getCount();
            }
        }

        List<String> winnerNames = new ArrayList<>();
        for (Car car : cars) {
            if (car.getCount() == maxCount) {
                winnerNames.add(car.getName());
            }
        }

        return winnerNames;
    }
}
