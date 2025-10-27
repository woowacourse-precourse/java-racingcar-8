package racingcar.io;

import java.util.List;
import racingcar.controller.dto.CarState;
import racingcar.controller.dto.RaceResult;
import racingcar.controller.dto.RoundSnapshot;

public class OutputHandler {

    public void printAskName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public void printAskAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public void printRaceResult(RaceResult raceResult) {
        printExecutionHeader();

        for (RoundSnapshot roundSnapshot : raceResult.getSnapshots()) {
            printRound(roundSnapshot);
        }

        printWinners(raceResult.getWinners());
    }

    public void printExecutionHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRound(RoundSnapshot snapshot) {
        for (CarState state : snapshot.getStates()) {
            System.out.println(state.getName() + " : " + "-".repeat(state.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
