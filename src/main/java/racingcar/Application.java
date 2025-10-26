package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import static racingcar.InputHandler.*;

public class Application {
    public static void main(String[] args) {
        List<String> names = inputName();
        List<Car> cars = Car.generateCars(names);
        int attempts = inputNumber();

        RacingGame racingGame = new RacingGame(
                () -> Randoms.pickNumberInRange(0, 9),
                cars,
                attempts
        );

        racingGame.play();

        List<String> winners = racingGame.getWinners();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
