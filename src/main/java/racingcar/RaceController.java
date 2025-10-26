package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RaceController {
    private final List<Car> cars;

    public RaceController(String[] carNames) {
        cars = new ArrayList<>();
        
        // 자동차 이름 별 객체 생성
        for (String name : carNames) {
            cars.add(new Car(name.trim()));
        }
    }

    // 동작 흐름 관리
    public void run(int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            moveCars();
            printCars();
            System.out.println();
        }
        printWinners();
    }

    private void moveCars() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    private void printCars() {
        for (Car car : cars) {
            car.printStatus();
        }
    }

    // 최종 우승자 계산
    private void printWinners() {
        int maxPosition = 0;
        List<String> winners = new ArrayList<>();

        // 최대 이동 거리 찾기
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }

        // 최대 이동 거리와 같은 자동차를 우승자로 추가
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
