package racingcar.view;

import java.util.List;

import racingcar.dto.CarStatusDto;

public class Output {
    private static final String MSG_RESULT = "실행 결과";
    private static final String MSG_FINAL_WINNER = "최종 우승자";
    private static final String MSG_COLON = " : ";
    private static final String MSG_DASH = "-";
    private static final String MSG_NEW_LINE = "\n";
    private static final String MSG_REST = ", ";

    private Output() {}

    public static void printExecutionResultMessage() {
        System.out.println(MSG_NEW_LINE + MSG_RESULT);
    }

    public static void printRoundResult(List<CarStatusDto> carStatuses) {
        for (CarStatusDto carStatus : carStatuses) {
            String output = carStatus.name() + MSG_COLON + MSG_DASH.repeat(carStatus.position());
            System.out.println(output);
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.print(MSG_FINAL_WINNER + MSG_COLON);
        System.out.println(String.join(MSG_REST, winners));
    }
}
