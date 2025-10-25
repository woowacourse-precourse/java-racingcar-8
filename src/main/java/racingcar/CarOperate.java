package racingcar;

import static java.lang.Integer.getInteger;
import static java.lang.Integer.parseInt;

import camp.nextstep.edu.missionutils.Randoms;
import camp.nextstep.edu.missionutils.Console;
import java.util.*;

public class CarOperate {
    public List<Car> cars = new ArrayList<>();
    OutputView view = new OutputView();
    public int tryCount;

    public void simulator() {
        initGame();
        runGame();
    }

    public void initGame() {
        System.out.println("  경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carName = Console.readLine();

        String[] names = carName.split(",");
        validateCarNames(names);
        for (String name : names) {
            Car car = new Car();
            car.setName(name);
            cars.add(car);
        }
        System.out.println("시도할 횟수는 몇 회인가요?");
        tryCount = Integer.parseInt(Console.readLine());
        System.out.println("실행결과");
    }

    public void runGame() {
        for (int i = 0; i < tryCount; i++) {
            for (Car car : cars) {
                onceSimulator(car);
            }
            view.printlnCarState(cars);
            view.printlnWinner(cars);
        }
    }

    public void onceSimulator(Car car) {
        int random = Randoms.pickNumberInRange(0, 9);
        if (random >= 4) {
            car.move();
        }
    }
    public void validateCarNames(String[] names) {
        for (String name : names) {
            name = name.trim(); // 공백 제거

            if (name.isEmpty() || name.length() > 5 || !name.matches("^[a-zA-Z]+$")) {
                throw new IllegalArgumentException();
            }
        }
    }


}

