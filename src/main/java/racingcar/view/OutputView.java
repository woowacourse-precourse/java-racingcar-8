package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class OutputView {

    public void printResultHeader() {
        System.out.println("실행 결과");
    }

//    라운드 중간중간 보여줄 자동차 상태들, 나중에 값 추가
    public void printRound() {

    }

    public void printWinners(List<Car> winners) {
        String winnerNames = String.join(", ",
                winners.stream()
                        .map(Car::getName)
                        .toList());
        System.out.println("최종 우승자 : " + winnerNames);
    }

}
