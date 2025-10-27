package racingcar;

import java.util.List;

public class Output {
    public static void printHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (int i = 0; i < cars.size(); i++) {
            Car c = cars.get(i);
            System.out.println(c.getName() + " : " + c.toDashLine());
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < winners.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(winners.get(i));
        }
        System.out.println("최종 우승자 : " + sb.toString());
    }
}
