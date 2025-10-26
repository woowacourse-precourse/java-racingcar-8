package racingcar.view;

import racingcar.dto.CarStatementDTO;
import racingcar.model.Car;

import java.util.List;

public class OutputView {

    public void printExecutionHeader() {
        System.out.println("\n실행 결과");
    }

    public void printWinnerHeader() {
        System.out.print("\n최종 우승자 : ");
    }

    private void printSingleCarExecution(CarStatementDTO statement) {
        System.out.printf("%s : %s\n", statement.name(), "-".repeat(statement.distance()));
    }

    public void printExecutionResults(List<CarStatementDTO> statements) {
        statements.forEach(this::printSingleCarExecution);
        System.out.println();
    }

    public void printWinner(List<String> winners) {
        String winnerString = String.join(", ", winners);
        System.out.print(winnerString);
    }
}
