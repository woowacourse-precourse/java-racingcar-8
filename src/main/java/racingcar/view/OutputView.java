package racingcar.view;

import racingcar.model.Car;

import java.util.List;

/*
* 콘솔 출력을 담당하는 View 클래스
* - 각 라운드별 자동차 위치 및 최종 우승자 결과 출력
*/
public class OutputView {
    public void printRoundResult(List<Car> cars) {
        for(Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        String winnerNames = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
