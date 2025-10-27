package racingcar;

import java.util.List;

public class RacePrinter {
    // 라운드별 실행 결과 출력
    public void printRound(List<Car> cars) {

        for (Car car : cars) {
            System.out.print(car.getName() + " : ");
            for (int i = 0; i < car.getPosition(); i++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    // 최종 우승자 출력
    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}