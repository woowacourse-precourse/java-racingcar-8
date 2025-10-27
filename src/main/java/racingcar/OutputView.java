package racingcar;

import java.util.List;

public class OutputView {
    private static final String PROGRESSBAR = "-";
    private static final String DELIMITER = ", ";

    public void raceStart() {
        System.out.println("\n실행 결과");
    }

    public void showRoundResult(List<CarDto> roundStatus) {
        StringBuilder sb = new StringBuilder();
        for (CarDto status : roundStatus) {
            sb.append(status.name()).append(" : ");
            sb.append(PROGRESSBAR.repeat(status.position()));
            System.out.println(sb);
            sb.setLength(0);
        }
        System.out.println();
    }

    public void showWinners(List<String> winnerNames) {
        StringBuilder sb = new StringBuilder();
        sb.append("최종 우승자 : ");
        sb.append(String.join(DELIMITER, winnerNames));
        System.out.println(sb);
    }
}
