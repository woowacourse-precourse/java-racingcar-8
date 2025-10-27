package racingcar;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    static Map<String,Integer> positionByCar = new LinkedHashMap<>();
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carsString = readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        String stringTryCount = readLine();
        Integer tryCount = Integer.parseInt(stringTryCount);
        System.out.println("실행 결과");

        String[] tokens = carsString.split(",");
        for (String token : tokens) {
            String name = token.trim();
            if (name.length() > 5) {
                throw new IllegalArgumentException();
            }
            positionByCar.put(name, 0);
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException();
        }
    }
}
