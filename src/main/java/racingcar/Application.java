package racingcar;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        int carCount = 3;

        //이름 입력받기
        List<String> carNames = new ArrayList<>();
        for (int i = 0; i < carCount; i++) {
            System.out.println((i + 1) + "번째 자동차 이름: ");
            carNames.add(inputView.readCarNames());
        }

        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name));
        }

        Cars cars = new Cars(carList);


        int rounds = 10;

        for (int i = 0; i < rounds; i++) {
            boolean canMove = (i % 2 == 0); //테스트용: 짝수 턴만 이동
            cars.raceOnce(canMove);
            outputView.printRound(cars);
        }
    }
}
