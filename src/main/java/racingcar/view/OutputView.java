package racingcar.view;

import racingcar.dto.CarStatementDTO;

import java.util.List;

/**
 * 콘솔에 시행횟수별 결과와 최종 우승자를 출력하는 클래스입니다.
 */
public class OutputView {

    public void printExecutionHeader() {
        System.out.println("\n실행 결과");
    }

    public void printWinnerHeader() {
        System.out.print("\n최종 우승자 : ");
    }

    /**
     * 단일 자동차의 시행별 현황을 포맷에 맞추어 출력합니다.
     *
     * @param statement 단일 자동차의 이름과 누적 주행 거리
     */
    private void printSingleCarExecution(CarStatementDTO statement) {
        System.out.printf("%s : %s\n", statement.name(), "-".repeat(statement.distance()));
    }

    /**
     * 전체 자동차의 시행별 현황을 포맷에 맞추어 출력합니다.
     *
     * @param statements 전체 자동차의 이름과 누적 주행 거리
     */
    public void printExecutionResults(List<CarStatementDTO> statements) {
        statements.forEach(this::printSingleCarExecution);
        System.out.println();
    }

    /**
     * 최종 우승자를 포맷에 맞추어 출력합니다.
     * 단일 우승자의 경우는 이름만, 공동 우승자의 경우는 사이사이 ','를 붙입니다.
     *
     * @param winners 최종 우승자의 문자열 리스트
     */
    public void printWinner(List<String> winners) {
        String winnerString = String.join(", ", winners);
        System.out.print(winnerString);
    }
}
