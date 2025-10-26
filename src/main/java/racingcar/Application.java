package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {

        //자동차 이름 입력
        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();

        //자동차 이름 입력값 validation
        if (carNamesInput == null || carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("carNamesInput.empty");
        }

        //이름 파싱 및 검증
        String[] rawCarNames = carNamesInput.trim().split(",");
        Map<String, Integer> carMap = new LinkedHashMap<>();
        Set<String> seen = new HashSet<>();
        for (String rawCarName : rawCarNames) {
            String carName = rawCarName.trim();
            if (carName.isEmpty()) {
                throw new IllegalArgumentException("carNamesInput.empty");
            }
            if (carName.length() > 5) {
                throw new IllegalArgumentException("carNamesInput.long");
            }
            if (!seen.add(carName)) {
                throw new IllegalArgumentException("carNamesInput.duplicate");
            }
            carMap.put(carName, 0);
        }
    }
}
