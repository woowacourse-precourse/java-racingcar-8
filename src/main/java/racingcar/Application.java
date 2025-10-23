package racingcar;


import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        OutPut.askCarNames();
        String carNames= Console.readLine();

        OutPut.askAttemptCounts();
        String attempts= Console.readLine();

        OutPut.printHeader();
        //TODO: 각 라운드 출력
    }
}
