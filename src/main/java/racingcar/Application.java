package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        String delimiter = ",";
        System.out.println("경주할 자동차 이름(영문)을 입력해 주세요. 이름은 쉼표(,)를 기준으로 구분하여 5자 이하만 가능합니다.");
        String userInput = Console.readLine();
        String[] carNames = Extraction.extract(userInput, delimiter);
        Validation.validateCarNames(carNames);
        System.out.println("시도할 횟수를 입력해 주세요.");
        int nAttempts = Integer.parseInt(Console.readLine());
        Validation.validateNoAttempts(nAttempts);
        Output.results(carNames,nAttempts);

    }
}
