package racingcar.view;

import racingcar.model.Car;

import java.util.List;

// 경주 진행 상황과 결과를 출력하는 클래스
public class RacingcarOutput {

    // 각 라운드에서 자동차 이름과 이동 거리를 출력한다.
    public static void printCarsPosition(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    // 최종 우승자 목록을 쉼표로 구분해 출력한다.
    public static void printWinners(List<Car> winners) {
        System.out.print("최종 우승자 : ");
        for (int i = 0; i < winners.size(); i++) {
            System.out.print(winners.get(i).getName());
            if (i < winners.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

}
