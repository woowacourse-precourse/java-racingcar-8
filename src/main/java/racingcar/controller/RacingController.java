package racingcar.controller;

import racingcar.exception.InputValidator;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.Input;
import racingcar.view.Output;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class RacingController {
    Input inputView = new Input();
    Output outputView = new Output();
    InputValidator inputValidator = new InputValidator();

    public void run() {
        try {
            String carNames = inputView.readCarName();
            inputValidator.validateCarNames(carNames);

            // 쉼표 이외의 다른 구분자 사용 여부 검사 (; : | / \ 등)
            if (carNames.matches(".*[;:\\|/\\\\!\\?\\.\\-].*")) {
                throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 구분되어야 합니다. 다른 구분자를 사용하지 마세요.");
            }

            // 구분자 쉼표(,)를 기준으로 자동차 이름을 분리
            List<String> carNamesList = Arrays.asList(carNames.split(",", -1));

            Set<String> seen = new HashSet<>();
            for (String name : carNamesList) {
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
                }

                if (name.length() > 5) {
                    throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
                }

                if (!seen.add(name)) {
                    throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
                }
            }

            String tryCount = inputView.readCarNumber();

            if (!tryCount.matches("\\d+")) {
                throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
            }
            if (Integer.parseInt(tryCount) < 0) {
                throw new IllegalArgumentException("시도 횟수는 0회 이상이어야 합니다.");
            }

            Cars cars = new Cars(carNamesList);

            System.out.println("실행 결과");
            for (int i = 0; i < Integer.parseInt(tryCount); i++) {
                cars.moveAll();
                outputView.printMoveStatus(cars.getCars());
            }

            int maxPosition = cars.getMaxPosition();
            Stream<Car> winnerCars = cars.getCars().stream().filter(car -> car.getPosition() == maxPosition);
            String winners = String.join(", ", winnerCars.map(Car::getName).toList());
            System.out.println("최종 우승자 : " + winners);
        } catch(Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
