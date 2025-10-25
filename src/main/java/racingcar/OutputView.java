package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    // 매 차수 실행 후, 모든 자동차의 이름과 현재 전진 상태(하이픈 - 출력)를 출력한다.
    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + generatePositionBar(car.getPosition()));
        }
        System.out.println();
    }

    private static String generatePositionBar(int position) {
        // 하이픈 반복 출력
        return "-".repeat(position);
    }

    // 최종 우승자를 쉼표(,)로 구분하여 "최종 우승자 : [이름1, 이름2...]" 형식으로 출력한다.
    public static void printWinners(List<String> winnerNames) {
        String winners = winnerNames.stream()
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + winners);
    }
}
