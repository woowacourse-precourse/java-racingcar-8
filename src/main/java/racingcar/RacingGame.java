package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 자동차 경주 게임의 핵심 로직을 담당하는 클래스
 * (자동차 생성, 턴 실행, 우승자 판별)
 */
public class RacingGame {

    private final List<Car> cars = new ArrayList<>();

    /**
     * 경주할 자동차들을 생성합니다.
     * @param carNames 쉼표로 구분된 자동차 이름 문자열
     */
    public RacingGame(String carNames) {
        // 1. Validator를 사용해 이름 전체를 검증합니다.
        Validator.validateCarNames(carNames);

        // 2. 검증이 통과되면 Car 객체를 생성합니다.
        String[] names = carNames.split(",");
        for (String name : names) {
            this.cars.add(new Car(name.trim()));
        }
    }

    /**
     * 게임의 한 턴을 실행합니다.
     * 모든 자동차가 0-9 사이의 랜덤 숫자를 뽑아 전진/멈춤을 결정합니다.
     */
    public void runOneTurn() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    /**
     * 현재 턴의 자동차 목록을 반환합니다.
     * @return 현재 상태의 Car 리스트
     */
    public List<Car> getCars() {
        return this.cars;
    }

    /**
     * 최종 우승자를 판별합니다.
     * @return 우승자 이름 리스트
     */
    public List<String> findWinners() {
        int maxPosition = findMaxPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    /**
     * 현재 자동차들 중 가장 멀리 간 위치를 찾습니다.
     * @return 가장 큰 position 값
     */
    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }
}