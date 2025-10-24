package racingcar.view.output;

import racingcar.domain.CarNameDelimiter;
import racingcar.domain.Cars;

public class ConsoleOutputView {

    public void printEnterCarNames(CarNameDelimiter carNameDelimiter) {
        System.out.printf("경주할 자동차 이름을 입력하세요.(이름은 %s 기준으로 구분)%n", carNameDelimiter);
    }

    public void printEnterMaxRound() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public void printExecutionResult() {
        System.out.println("실행 결과");
    }

    public void printRoundResult(Cars participants) {
        System.out.println(participants);
    }

    public void printWinner(Cars winner) {
        System.out.println("최종 우승자 : " + winner.names());
    }
}
