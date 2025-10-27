package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {

    static Map<String, Integer> positionByCar = new LinkedHashMap<>();

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carsInput = readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCountInput = readLine();

        List<String> carNames = parseCarNames(carsInput);
        initPositions(carNames);
        int tryCount = parseTryCount(tryCountInput);

        System.out.println("실행 결과");
        for (int i = 0; i < tryCount; i++) {
            moveCarsOneRound();
            printRoundResult();
        }
        printWinners();
    }

    /* ------------ 입력 파싱/검증 ------------- */

    private static List<String> parseCarNames(String input) {
        if (input == null) {
            throw new IllegalArgumentException("자동차 이름 입력이 비었습니다.");
        }
        String[] tokens = input.split(",");
        List<String> names = new ArrayList<>();
        for (String token : tokens) {
            String name = normalizeAndValidateName(token);
            names.add(name);
        }
        return names;
    }

    private static String normalizeAndValidateName(String raw) {
        String name = raw == null ? "" : raw.trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + name);
        }
        return name;
    }

    private static void initPositions(List<String> carNames) {
        positionByCar.clear();
        for (String name : carNames) {
            positionByCar.put(name, 0);
        }
    }

    private static int parseTryCount(String input) {
        if (input == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 비었습니다.");
        }
        String s = input.trim();
        try {
            int n = Integer.parseInt(s);
            if (n <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.", e);
        }
    }

    /* ------------ 경주 로직/출력 ------------- */

    private static void moveCarsOneRound() {
        for (Map.Entry<String, Integer> e : positionByCar.entrySet()) {
            int draw = pick0to9();
            if (shouldMove(draw)) {
                e.setValue(e.getValue() + 1);
            }
        }
    }

    private static void printRoundResult() {
        for (Map.Entry<String, Integer> e : positionByCar.entrySet()) {
            System.out.println(e.getKey() + " : " + "-".repeat(e.getValue()));
        }
        System.out.println();
    }

    private static int maxPosition() {
        return positionByCar.values().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);
    }

    private static List<String> findWinners() {
        int max = maxPosition();
        List<String> winners = new ArrayList<>();
        for (Map.Entry<String, Integer> e : positionByCar.entrySet()) {
            if (e.getValue() == max) {
                winners.add(e.getKey());
            }
        }
        return winners;
    }

    private static void printWinners() {
        List<String> winners = findWinners();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    /* ------------ 보조 메서드 ------------- */

    private static boolean shouldMove(int n) {
        return n >= 4;
    }

    private static int pick0to9() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
