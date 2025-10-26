package racingcar.view;

import java.util.List;
import java.util.Map;

public class OutputView {
    private static final String RESULT = "실행 결과";
    private static final String FINAL_WINNER = "최종 우승자 : ";
    public void roundResultPrint(Map<Integer, String> roundResult) {
        System.out.println(RESULT);

        roundResult.forEach((round, result)->{
            System.out.println(result);
            System.out.println();
        });
    }

    public void finalWinner(List<String> winner){
        System.out.print(FINAL_WINNER);
        System.out.println(String.join(",", winner));
    }
}
