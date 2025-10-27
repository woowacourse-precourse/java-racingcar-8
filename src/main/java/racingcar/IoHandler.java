package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class IoHandler {

    public static String getCarNames(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public static int getTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return Integer.parseInt(input);
    }

    public static void startRace(){
        System.out.println("\n실행 결과");
    }

    public static void printWinners(List<Car> winnerCars){
        String winnerNames = winnerCars.stream()
                .map(Car::getName)
                .reduce((a, b) -> a + ", " + b)
                .orElse("");

        System.out.println("최종 우승자 : " + winnerNames);
    }
}
