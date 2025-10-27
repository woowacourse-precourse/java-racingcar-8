package racingcar.util.printer;

import java.util.List;
import racingcar.model.Racing;
import racingcar.model.RacingCar;

public class Printer {

    public void printResult(Racing racing) {
        System.out.println("실행결과");
        System.out.printf("최종 우승자 : %s", racing.determineWinner());
    }

    public void printLap(List<RacingCar> racingCarList) {
        racingCarList.forEach(System.out::println);
    }

}
