package racingcar;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> names) {
        List<Car> temp = new ArrayList<>();
        for (String n : names) {
            temp.add(new Car(n));
        }
        this.cars = temp;
    }

    // 한 턴 실행
    public void raceOnce() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.moveIf(randomNumber); // 4 이상이면 한 칸 이동
        }
    }

    // 현재 자동차 상태를 출력용으로 반환
    public List<Car> getCars() {
        return cars;
    }

    // 최종 우승자 계산
    public List<String> getWinners() {
        List<String> winners = new ArrayList<>();
        int max = cars.stream().mapToInt(Car::getPosition).max().orElse(0);

        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
