package racingcar;

import java.util.HashMap;
import java.util.List;

public class ConsolePrinter {
    private ConsolePrinter() {
    }

    public static void initPrint() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static void roundNumberPrint() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static void printRacingResult(HashMap<CarKey, Integer> records, List<String> names, int times) {
        for (int round = 1; round <= times; round++) {
            StringBuilder stringBuilder = new StringBuilder();
            for (String name : names) {
                int score = records.get(new CarKey(name, round));
                stringBuilder.append(name)
                        .append(" : ")
                        .append("-".repeat(score)) // 전진한 만큼 "-" 출력
                        .append("\n");
            }
            System.out.println(stringBuilder);
        }
    }

    public static void printWinners(List<String> winners) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("최종 우승자 : ");
        for (String winner : winners) {
            stringBuilder.append(winner).append(" ,");
        }
        System.out.println(removeEndCharacters(stringBuilder));
    }

    // (" ,")  로 끝나는 경우 삭제
    private static StringBuilder removeEndCharacters(StringBuilder stringBuilder) {
        int length = stringBuilder.length();
        if (String.valueOf(stringBuilder.charAt(length - 1)).equals(",")) {
            return stringBuilder.delete(length - 2, length);
        }
        return stringBuilder;
    }
}
