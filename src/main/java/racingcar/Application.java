package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        ArrayList<String> carNames = getCarNames();
        Integer roundCount = getRoundCount();
    }

    private static Integer getRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = readLine();
        return Integer.valueOf(input);
    }

    private static ArrayList<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();
        String[] tokens = input.split(",");
        ArrayList<String> carNames = new ArrayList<>();
        for (String token : tokens) {
            carNames.add(validateCarName(token));
        }
        return carNames;
    }

    private static String validateCarName(String token) {
        String carName = token.strip();
        if (carName.length() > 5) {
            throw new IllegalArgumentException();
        }
        return carName;
    }
}
