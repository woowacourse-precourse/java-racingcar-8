package racingcar.io;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.repository.RaceHistory;
import racingcar.domain.Car;

public class ViewConsole {

    private ViewConsole() {
    }

    public static String readNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public static String readCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }

    public static void printResult(RaceHistory raceHistory) {
        System.out.println("실행 결과");
        List<List<Car>> history = raceHistory.getHistory();
        for (List<Car> cars : history) {
            for (Car car : cars) {
                System.out.println(car);
            }
            System.out.println();
        }

        List<String> winners = raceHistory.getWinner().stream()
                .map(Car::getName)
                .toList();
        System.out.println("최종 우승자 : " + String.join(",", winners));
    }

}
