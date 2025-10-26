package racingcar;

import java.util.ArrayList;
import java.util.List;

public class OutputView {

    public void printlnCarState(List<Car> cars) {
        for (Car car : cars) {
            StringBuilder distance = new StringBuilder();

            // 자동차의 이동 거리(state)에 따라 '-'를 출력
            for (int i = 0; i < car.getState(); i++) {
                distance.append("-");
            }

            System.out.println(car.getName() + " : " + distance);


        }

        System.out.println(); // 라운드 간 줄바꿈
    }

    public void printlnWinner(List<Car> cars) {
        int maxDistance = cars.stream()
                .mapToInt(Car::getState)
                .max()
                .orElse(0);
        List<String> winners = new ArrayList<>();

        for (Car car : cars) {
            if (car.getState() == maxDistance) {
                winners.add(car.getName());
            }
        }
        System.out.println("최종 우승자 : " + String.join(", ", winners));

    }


}
