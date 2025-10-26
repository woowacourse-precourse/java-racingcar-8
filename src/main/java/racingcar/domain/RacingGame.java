package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    // 선수 명단 저장용
    private final List<Car> cars;

    // 입력값은 이미 Validator에서 검증 완료
    public RacingGame(String carNamesInput) {
        this.cars = Arrays.stream(carNamesInput.split(","))
                .map(name -> new Car(name.trim()))
                .collect(Collectors.toList());
    }

    // 라운드 진행, 진행상황 출력은 따로 View에서 구현 예정
    public void singleRound() {
        for (Car car : cars) {
            car.move();
        }
    }
}
