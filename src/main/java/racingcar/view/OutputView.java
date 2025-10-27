package racingcar.view;

import java.util.List;

public class OutputView {
    public static void outputStart() {
        System.out.println("\n실행 결과");
    }

    public static void outputFinalResult(List<String> winnerNames) {
        System.out.println(String.format("최종 우승자 : %s"
                , String.join(", ", winnerNames)));
    }
}
