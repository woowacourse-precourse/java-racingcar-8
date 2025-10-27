package racingcar.output;

import java.util.List;

/**
 * 출력 클래스
 * 경주 결과와 우승자를 출력하는 역할을 담당합니다.
 */
public final class Output {
    private Output() {}

    /**
     * 실행 결과 헤더를 출력합니다.
     */
    public static void printExecutionResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    /**
     * 한 라운드의 결과를 출력합니다.
     * @param results 각 자동차의 결과 문자열 리스트
     */
    public static void printRoundResult(List<String> results) {
        for (String result : results) {
            System.out.println(result);
        }
        System.out.println();
    }

    /**
     * 최종 우승자를 출력합니다.
     * @param winnerNames 우승자 이름 리스트
     */
    public static void printWinners(List<String> winnerNames) {
        System.out.println("최종 우승자 : " + String.join(", ", winnerNames));
    }
}
