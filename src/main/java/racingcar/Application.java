package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Application {
    private static final int MAX_RANDOM = 9;
    private static final int MOVE_THRESHOLD = 4;

    public static void main(String[] args) {
        // 자동차 이름 입력
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        if (inputNames.trim().isEmpty()) {
            throw new IllegalArgumentException("이름이 공백만 입력되거나 입력되지 않았습니다.");
        }

        String[] names = inputNames.split(",");
        Map<String, Integer> carMap = new LinkedHashMap<>();

        for (String name : names) {
            name = name.trim();
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1~5자만 가능합니다.");
            }
            if (carMap.containsKey(name)) {
                throw new IllegalArgumentException("중복된 자동차 이름: " + name);
            }
            carMap.put(name, 0);
        }

        // 시도 횟수 입력
        System.out.println("시도할 회수는 몇회인가요?");
        String inputTry = Console.readLine();
        int tryCount;
        try {
            tryCount = Integer.parseInt(inputTry);
            if (tryCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("자연수만 입력 가능합니다.");
        }

        // 경기 진행
        for (int i = 0; i < tryCount; i++) {
            for (String name : carMap.keySet()) {
                int moved = moveStep();
                int distance = carMap.get(name) + moved;
                carMap.put(name, distance);
                printDash(name, distance);
            }
            System.out.println();
        }

        // 결과 계산 및 출력
        int maxDistance = -1;
        List<String> nameWinner = new ArrayList<>();
        for (String name : carMap.keySet()) {
            if (carMap.get(name) > maxDistance) {
                nameWinner = new ArrayList<>();
                nameWinner.add(name);
                maxDistance = carMap.get(name);
            } else if (carMap.get(name) == maxDistance) {
                nameWinner.add(name);
            }
        }
        System.out.println("최종 우승자 : " + String.join(", ", nameWinner));
    }

    // 이동 결정 메서드
    private static int moveStep() {
        int randomNumber = Randoms.pickNumberInRange(0, MAX_RANDOM);
        if (randomNumber >= MOVE_THRESHOLD) {
            return 1;
        }
        return 0;
    }

    // 출력 메서드
    public static void printDash(String name, int count) {
        System.out.print(name + " : ");
        for (int i = 0; i < count; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}