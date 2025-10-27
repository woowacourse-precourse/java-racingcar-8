package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Record;
import racingcar.util.CsvUtil;

import java.util.List;
import java.util.Map;

/**
 * 경주 결과를 사용자에게 출력하는 뷰이다.
 */
public class OutputView {
    private static final String EXECUTION_RESULT_MESSAGE = "실행 결과";
    private static final String WINNER_RESULT_MESSAGE = "최종 우승자";

    private static final String COLON = " : ";
    private static final String DASH = "-";

    /**
     * 라운드별 진행 결과를 출력한다.
     *
     * @param records 라운드별 기록 목록
     */
    public void printReport(List<Record> records) {
        System.out.println(EXECUTION_RESULT_MESSAGE);

        for (Record record : records) {
            Map<Car, Integer> score = record.getScore();

            printCarRoundScoreRecord(score);
            System.out.println();
        }
    }

    /**
     * 최종 우승자를 출력한다.
     *
     * @param winners 우승자 이름 목록
     */
    public void printWinners(List<String> winners) {
        String convertedWinners = CsvUtil.convertListToCsv(winners);
        System.out.println(WINNER_RESULT_MESSAGE + COLON + convertedWinners);
    }

    private void printCarRoundScoreRecord(Map<Car, Integer> score) {
        for (Map.Entry<Car, Integer> entry : score.entrySet()) {
            String carName = entry.getKey().getName();

            if (entry.getValue() == 0) {
                System.out.println(carName + COLON);
                continue;
            }
            System.out.println(carName + COLON + drawDistance(entry.getValue()));
        }
    }

    private String drawDistance(int length) {
        return DASH.repeat(length);
    }
}
