package racingcar.view;

import java.util.List;
import racingcar.application.dto.CarStatusDto;
import racingcar.util.StringUtils;

public class OutputView {

    private static final String EXECUTION_RESULT = "실행 결과";
    private static final String WINNERS_PREFIX = "최종 우승자 : ";

    public void printExecutionHeader() {
        System.out.println(EXECUTION_RESULT);
    }

    public void printRoundStatus(List<CarStatusDto> roundStatus) {
        for (String line : formatRound(roundStatus)) {
            System.out.println(line);
        }
        System.out.println();
    }

    public void printWinners(String winnersCsv) {
        System.out.println(WINNERS_PREFIX + winnersCsv);
    }

    private List<String> formatRound(List<CarStatusDto> roundStatus) {
        return roundStatus.stream()
            .map(status -> StringUtils.formatStatusLine(status.name(), status.position()))
            .toList();
    }
}
