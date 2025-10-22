package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        String input = InputView.inputCarName();
        Integer trialCount = InputView.getTrialCount();

        String[] carNames = input.split(",");
        List<Car> cars = new ArrayList<>();
        for (int i = 0; i < carNames.length; i++) {
            cars.add(Car.create(carNames[i]));
        }

        System.out.println("실행 결과");

        for (int i = 0; i < trialCount; i++) {
            StringBuilder result = new StringBuilder();
            for (Car car : cars) {
                int randomNumber = Randoms.pickNumberInRange(0, 9);
                if (randomNumber >= 4) {
                    car.move();
                }
            }

            for(Car car : cars) {
                String name = car.getName();
                int position = car.getPosition();
                result.append(name).append(" : ").append("-".repeat(position)).append("\n");
            }

            System.out.println(result.toString());
        }

        StringBuilder answerBuilder = new StringBuilder();
        answerBuilder.append("최종 우승자 : ");

        Collections.sort(cars);
        int maxPosition = cars.getFirst().getPosition();
        List<String> winners = new ArrayList<>();
        for(Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            } else {
                break;
            }
        }
        answerBuilder.append(String.join(", ", winners));


        System.out.println(answerBuilder.toString());
    }
}
