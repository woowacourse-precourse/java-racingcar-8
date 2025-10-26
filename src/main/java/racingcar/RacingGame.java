package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
    private final List<Car> cars = new ArrayList<>();

    /**
     * 자동차 이름들로 Car 객체 리스트를 생성하고, 유효성 검사를 수행합니다.
     *
     * @param carNames 쉼표로 구분된 자동차 이름 문자열
     */
    public RacingGame(String carNames) {
        // Validator를 사용해 전체 이름 문자열을 먼저 검증합니다.
        // "pobi,woni,jun" 통째로 검사
        Validator.validateCarNames(carNames);

        // 검증이 통과되면 Car 객체를 생성합니다.
        for (String name : carNames.split(",")) {
            // trim()으로 공백을 제거한 이름을 Car 객체로 만듭니다.
            this.cars.add(new Car(name.trim()));
        }
    }

    /**
     * 모든 자동차를 한 턴씩 전진시킵니다.
     * 0에서 9 사이의 무작위 값을 뽑아 전진/멈춤을 결정합니다.
     */
    public void raceOneTurn() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    /**
     * 현재 자동차들의 상태(이름과 위치)를 반환합니다.
     *
     * @return Car 객체 리스트
     */
    public List<Car> getCars() {
        // View에서 현재 상태를 출력하기 위해 사용합니다.
        return this.cars;
    }

    /**
     * 가장 멀리 전진한 자동차(들)을 찾아 우승자로 반환합니다.
     *
     * @return 우승자 이름 리스트
     */
    public List<String> findWinners() {
        // 1. 가장 멀리 간 위치(maxPosition)를 찾습니다.
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0); // 차가 없는 경우(예외 케이스) 0 반환

        // 2. maxPosition과 동일한 위치를 가진 모든 차의 이름을 리스트로 만듭니다.
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
