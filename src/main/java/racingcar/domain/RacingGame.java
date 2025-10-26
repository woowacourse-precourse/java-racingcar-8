package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    // 선수 명단 저장용
    private final List<Car> cars;

    // 입력받은 명단대로 cars에 저장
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

    // cars 중에서 가장 멀리 간 차의 포지션 반환
    public int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    // 우승자 리스트로 반환
    public List<String> findWinners() {

        int maxPosition = findMaxPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    // getter, 현재 명단 상의 자동차 상태 전달
    public List<Car> getCars() {
        return cars;
    }
}
