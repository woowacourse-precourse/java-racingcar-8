package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;

public class Racingcar {

    public void run() {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String carNames[] = parseAndValidateCarNames(input);

    }

    private String[] parseAndValidateCarNames(String input) {
        String[] carNames = Arrays.stream(input.split(","))
                .map(String::trim)
                .toArray(String[]::new);

        for(String name : carNames) {
            validateCarName(name);
        }

        return carNames;
    }

    private void validateCarName(String name) {
        if(name.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if(name.length() > 5) {
            throw new IllegalArgumentException();
        }
    }
}
