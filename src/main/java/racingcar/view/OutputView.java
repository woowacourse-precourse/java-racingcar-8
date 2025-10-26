package racingcar.view;

import racingcar.dto.RoundResultDto;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private OutputView() {
    }

    public static void printTitle() {
        System.out.println("\n실행 결과");
    }

    public static void printRoundResult(List<RoundResultDto> results) {
        for (RoundResultDto roundResult : results) {
            for (String resultLine : roundResult.getResults()) {
                System.out.println(resultLine);
            }
            System.out.println();
        }
    }

    public static void printWinners(List<String> winners) {
        String collect = winners.stream()
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + collect);
    }
}
