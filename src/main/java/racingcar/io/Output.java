package racingcar.io;

import racingcar.domain.RaceWinner;
import racingcar.domain.RaceCar;

import java.util.List;


public class Output {

    public static void RaceTitle() {
        System.out.println("실행 결과");
    }

    public static void RaceDetail(List<RaceCar> raceCars) {
        for (RaceCar raceCar : raceCars) {
            System.out.println(raceCar.toString());
        }
        System.out.println();
    }

    public static void RaceResult(RaceWinner raceWinner) {
        System.out.println("최종 우승자 : " + raceWinner.getWinners());
    }

}
