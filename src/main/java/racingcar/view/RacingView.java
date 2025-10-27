package racingcar.view;

import racingcar.exception.ExceptionUtil;
import racingcar.exception.GeneralError;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class RacingView {
    private final InputProvider inputProvider;

    public RacingView(InputProvider inputProvider) {
        this.inputProvider = inputProvider;
    }

    private String readLine() {
        try {
            return inputProvider.readLine();
        } catch (NoSuchElementException e) {
            ExceptionUtil.throwIllegalArgumentException(GeneralError.EMPTY_INPUT);
        }
        return null;
    }

    public String inputCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return this.readLine();
    }

    public String inputRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return this.readLine();
    }

    public void printRaceStart() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRoundResult(Map<String, Integer> roundResult) {
        roundResult.forEach((name, position) ->
                System.out.println(name + " : " + "-".repeat(position)));
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 :" + String.join(", ", winners));
    }

    public void viewClose(){
        inputProvider.close();
    }
}
