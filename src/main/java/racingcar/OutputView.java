package racingcar;

import java.util.List;

public class OutputView {
    
    public static void printResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }
    
    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + car.getPositionDisplay());
        }
        System.out.println();
    }
    
    public static void printWinners(List<String> winners) {
        String winnersText = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnersText);
    }
}