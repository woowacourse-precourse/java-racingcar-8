package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,), 기준으로 구분");

        String carNames = Console.readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCount = Console.readLine();
        int tryNum = Integer.parseInt(tryCount);

        System.out.println("실행 결과");

        String[] carNamesArray = carNames.split(",");
        List<Car> cars = new ArrayList<>();
        for(String name : carNamesArray) {
            cars.add(new Car(name));
        }

        for (int i = 0; i < tryNum; i++) {
            for(Car car : cars) {
                moveRandFront(car);
            }
            printThisTurn(cars);
        }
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
    }
}
