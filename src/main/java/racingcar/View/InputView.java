package racingcar.View;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;
import java.util.Arrays;

import racingcar.Util.Validator;

public class InputView {
    public static List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        List<String> carNameList = Arrays.stream(Console.readLine().split(","))
                .map(String::trim)
                .toList();
        Validator.validateDuplicateName(carNameList);
        return carNameList;
    }
    public static int readTrialNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int trialCount = Integer.parseInt(Console.readLine());
        Validator.trialCount(String.valueOf(trialCount));
        return trialCount;
    }
}
