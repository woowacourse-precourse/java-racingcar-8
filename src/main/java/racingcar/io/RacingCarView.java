package racingcar.io;
import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.domain.RacingCar;

public class RacingCarView {

    public void printInputCarNames() {
        System.out.println("경주할 자동차 이름(이름은 쉼표(,) 기준으로 구분)");
    }

    public String readInputCarNames(){
        return Console.readLine();
    }

    public void printInputAttemptCount() {
        System.out.println("시도할 횟수");
    }

    public int readInputAttemptCount(){
        return Integer.parseInt(Console.readLine());
    }

    public void printRacingStart() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRacingGame(List<RacingCar> result) {
        for (RacingCar racingCar : result) {
            System.out.println(racingCar.getCarName() + " : " + "-".repeat(racingCar.getForwardCount()));
        }
        System.out.println();
    }

    public void printRacingResult(List<String> winners) {
        String winnerString = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerString);
    }
}
