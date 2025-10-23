package racingcar;


import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        OutPut.askCarNames();
        String inputCarNames = Console.readLine();
        List<String> catNames = Validators.parseAndValidateNames(inputCarNames);

        OutPut.askAttemptCounts();
        String inputAttempts = Console.readLine();
        int attempts = Validators.validateAttempts(inputAttempts);

        OutPut.printHeader();
        //TODO: 각 라운드 출력
    }
}
