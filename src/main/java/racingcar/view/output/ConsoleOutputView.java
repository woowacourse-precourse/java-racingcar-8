package racingcar.view.output;

import racingcar.domain.RaceRecorder;
import racingcar.domain.Winners;
import racingcar.util.CarNameParser;

public class ConsoleOutputView {

    public void printEnterCarNames() {
        System.out.printf("경주할 자동차 이름을 입력하세요.(이름은 %s 기준으로 구분)%n", CarNameParser.delimiterName());
    }

    public void printEnterMaxRound() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }


    public void printRoundResult(RaceRecorder raceRecorder) {
        System.out.println("\n실행 결과");
        System.out.println(raceRecorder.toString());
    }

    public void printWinner(Winners winners) {
        System.out.println("최종 우승자 : " + winners.toString());
    }
}
