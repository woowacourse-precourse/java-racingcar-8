package racingcar;

import java.util.List;

public class OutputView {
    public static void printRaceResultHeader() {
        System.out.println("\n실행 결과");
    }

    /**
     * 자동차의 현재 상태(위치)를 출력합니다. (예: pobi : ---)
     *
     * @param car 현재 자동차
     */
    public static void printCarStatus(Car car) {
        StringBuilder positionBar = new StringBuilder();
        for (int i = 0; i < car.getPosition(); i++) {
            positionBar.append("-");
        }
        System.out.println(car.getName() + " : " + positionBar);
    }

    /**
     * 레이스 한 턴이 끝난 후 공백 라인을 출력합니다.
     */
    public static void printNewLine() {
        System.out.println();
    }

    /**
     * 최종 우승자를 출력합니다.
     *
     * @param winners 우승자 이름 목록
     */
    public static void printWinners(List<String> winners) {
        // String.join()을 사용하면 indent가 1단계 줄어듭니다.
        String winnerString = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerString);
    }
}
