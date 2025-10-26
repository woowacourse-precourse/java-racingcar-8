package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
    }
    public String InputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public int InputCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Integer.parseInt(Console.readLine());
    }

    public List<String> ParseCarNames(String carNames) {
        String[] parseCarNameArray = carNames.split(",");
        List<String> result = Arrays.stream(parseCarNameArray).toList();
        return result;
    }

    public void ValidateCarNameLength(List<String> carNamesArray) {
        for (String carName : carNamesArray) {
            if (carName.length() > 5) {
                throw new IllegalArgumentException("5자 이하인 이름만 가능합니다.");
            }
        }
    }

    public int GenerateRandomNumbers() {
        return Randoms.pickNumberInRange(0, 9);
    }

}
