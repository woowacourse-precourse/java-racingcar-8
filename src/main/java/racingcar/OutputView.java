package racingcar;

import java.util.List;

public class OutputView {

    private OutputView() {
    }


    public static void printExecutionHeader() {
        System.out.println("\n실행 결과");
    }


    // 현재 라운드의 자동차 상태를 출력
    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionDash = convertPositionToDash(car.getPosition());
            System.out.println(car.getName() + " : " + positionDash);
        }
    }

    // 자동차의 position 값을 '-' 문자로 변환
    private static String convertPositionToDash(int position) {
        return "-".repeat(position);
    }

    // 빈 줄 출력
    public static void printNewLine() {
        System.out.println();
    }

    // 최종 우승자 목록  출력
    public static void printWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}