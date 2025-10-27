package racingcar.app;

import camp.nextstep.edu.missionutils.Console;

public class InputCars {
    public String[] inputCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String[] rawNames = Console.readLine().split(",");
        String[] names = new String[rawNames.length];

        for (int i = 0; i < rawNames.length; i++) {
            names[i] = rawNames[i].trim();
        }
        return names;
    }

    public int inputRaceCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Integer.parseInt(Console.readLine());
    }
}