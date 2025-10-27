package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {
    public void outputResultHeader() {
        System.out.println("\n실행 결과");
    }

    /**
     * 경기별 실행 결과를 출력하기 ("pobi : ---")
     */
    public void outputRacingResult(List<Car> cars) {
        for (Car car : cars) {
            String positionBar = "-".repeat(car.getPosition());
            System.out.printf("%s : %s\n", car.getName(), positionBar);
        }
        System.out.println(); // 경주 간 구분을 위해 한 줄을 띄우기
    }

    /**
     * 최종 우승자 출력하기
     * 최종 우승자가 여러 명일 경우 쉼표(, )로 구분합니다
     */
    public void inputWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}
