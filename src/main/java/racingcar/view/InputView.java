package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validator;

public class InputView {
    public String[] readCarNames(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String[] carNames = input.split(",");

        for(int i=0;i<carNames.length;i++){
            carNames[i] = carNames[i].trim();
            Validator.validateCarName(carNames[i]);
        }

        return carNames;
    }

    public int readAttemptCount(){
        System.out.println("시도할 횟수를 입력하세요.");
        String input = Console.readLine();

        try {
            int attemptCount = Integer.parseInt(input);
            Validator.validateAttemptCount(attemptCount);
            return attemptCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수만 입력할 수 있습니다.");
        }
    }
}
