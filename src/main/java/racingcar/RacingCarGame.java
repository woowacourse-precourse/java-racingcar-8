package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.HashMap;
import java.util.Map;

public class RacingCarGame {
    Map<String, Integer> carMap = new HashMap<>();

    public Map<String, Integer> getCarMap() {
        return carMap;
    }

    public void play() {
        readCarNames();
    }

    public void readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)\n");
        String input = Console.readLine();
        String[] carNames = input.split(",");
        for (String carName : carNames) {
            carMap.put(carName, 0);
        }
    }
}
