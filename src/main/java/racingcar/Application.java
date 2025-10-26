package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;


public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = Console.readLine();
        List<String> names = InputValidator.parseNames(rawNames);
        InputValidator.validateNames(names);

        Map<String, Integer> cars = new LinkedHashMap<>();
        for (String n : names) cars.put(n, 0);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String rawRounds = Console.readLine();
        int rounds = InputValidator.validateRounds(rawRounds);
        System.out.println();

        RacingGame game = new RacingGame(cars);

        System.out.println("실행 결과");
        for (int i=0; i<rounds; i++){
            game.playRound();
            printRound(game.getCars());
            System.out.println();
        }

        System.out.println("최종 우승자 : " + game.winnerNames());
    }

    private static void printRound(Map<String, Integer> cars){
        for (Map.Entry<String, Integer> car : cars.entrySet()) {
            System.out.println(car.getKey() + " : " + "-".repeat(car.getValue()));
        }
    }
}
