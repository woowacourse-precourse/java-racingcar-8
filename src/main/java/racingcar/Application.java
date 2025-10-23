package racingcar;


import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        OutPut.askCarNames();
        String carNames= Console.readLine();
        List<String> names=Validators.parseAndValidateNames(carNames);

        OutPut.askAttemptCounts();
        String attempts= Console.readLine();

        OutPut.printHeader();
        //TODO: 각 라운드 출력
    }
}
