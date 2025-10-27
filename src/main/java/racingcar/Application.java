package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        // 1. 자동차 이름 입력 받기
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        // 2. 쉼표로 분리
        String[] carNames = input.split(",");

        // 3. Car 객체들 생성 (이때 자동으로 5자 검증됨)
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }

        // 임시로 확인용 출력
        System.out.println("생성된 자동차 수: " + cars.size());
        for (Car car : cars) {
            System.out.println("자동차: " + car.getName());
        }
    }
}