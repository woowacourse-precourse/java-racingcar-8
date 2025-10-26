package racingcar;

import java.io.Console;
import java.util.List;

public class Application {

    private static List<String> names;
    private static List<Car> cars;
    private static int attempts;

    public static void main(String[] args) {
        input();
    }

    public static void input() {
        Console console = System.console();

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        names = Validator.validateAndParseNames(console.readLine());

        System.out.println("시도할 횟수는 몇 회인가요?");
        attempts = Validator.validateAttempts(console.readLine());
    }
}
