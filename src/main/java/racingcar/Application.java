package racingcar;

import static racingcar.veiw.InputView.getAttemptsNumber;
import static racingcar.veiw.InputView.getCarNames;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        String carList = getCarNames();
        String attemptsNumber = getAttemptsNumber();

        System.out.println(carList);
        System.out.println(attemptsNumber);
    }
}
