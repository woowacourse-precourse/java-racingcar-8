package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    // 우승자 기준값(최대 전진 횟수)
    private static int maxPosition() {
        return positionByCar.values().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);
    }

    // 우승자 목록 추출
    private static List<String> findWinners() {
        int max = maxPosition();
        return positionByCar.entrySet().stream()
                .filter(e -> e.getValue() == max)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // 우승자 출력
    private static void printWinners() {
        List<String> winners = findWinners();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
    private static void printRoundResult() {
        for (Map.Entry<String, Integer> e : positionByCar.entrySet()) {
            String name = e.getKey();
            int pos = e.getValue();
            System.out.println(name + " : " + "-".repeat(pos));
        }
        System.out.println(); // 라운드 사이 빈 줄
    }
    private static void moveCarsOneRound() {
        for (Map.Entry<String, Integer> e : positionByCar.entrySet()) {
            int draw = pick0to9();
            if (shouldMove(draw)) {
                e.setValue(e.getValue() + 1);
            }
        }
    }

    private static boolean shouldMove(int n) {
        return n >= 4;
    }

    private static int pick0to9() {
        return Randoms.pickNumberInRange(0, 9);
    }
    static Map<String,Integer> positionByCar = new LinkedHashMap<>();
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carsString = readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        String stringTryCount = readLine();
        int tryCount = Integer.parseInt(stringTryCount);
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

        for (int i = 0; i < tryCount; i++) {
            moveCarsOneRound();
            printRoundResult();
        }
        printWinners();
    }


}
