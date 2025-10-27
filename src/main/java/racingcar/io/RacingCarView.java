package racingcar.io;
import camp.nextstep.edu.missionutils.Console;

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

    public void printRacingGameByCar(String carName, int count) {
        System.out.println(carName + " : " + "-".repeat(count));
        System.out.println();
    }

    public void printRacingResult(String finalResult) {
        System.out.println("\n최종 우승자 : " + finalResult);
    }
}
