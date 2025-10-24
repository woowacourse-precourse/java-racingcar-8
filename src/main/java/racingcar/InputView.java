package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.List;
import java.util.regex.Pattern;

public class InputView {

    public static void inputCar() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        List<Car> cars = carNameParser(readLine());
    }

    public static void inputNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int number = numberParser(readLine());
    }

    public static List<Car> carNameParser(String input) {
        return Pattern.compile(",")
                .splitAsStream(input)
                .peek(name -> {
                    if (name.length() > 5) {
                        throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
                    }
                    if (name.isBlank()) {
                        throw new IllegalArgumentException("잘못된 입력입니다.");
                    }
                })
                .map(name -> new Car(name, 0))
                .toList();
    }

    public static int numberParser(String input) {
        int number = 0;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        } catch (Exception e) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        return number;
    }

}
