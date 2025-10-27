package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RacingGame {
    private static final int FORWARD_CONDITION = 4;
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    private final List<Car> cars;

    /**
     * 자동차 경주 게임을 생성한다.
     *
     * @param carNames 쉼표로 구분된 자동차 이름 문자열
     */
    public RacingGame(String carNames) {
        this.cars = createCars(carNames);
    }

    /**
     * 자동차 이름 문자열로부터 자동차 목록을 생성한다.
     *
     * @param carNames 쉼표로 구분된 자동차 이름 문자열
     * @return 생성된 자동차 목록
     */
    private List<Car> createCars(String carNames) {
        List<Car> carList = new ArrayList<>();
        String[] names = carNames.split(",");
        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    /**
     * 한 라운드를 실행한다.
     * 각 자동차는 무작위 값이 4 이상이면 전진한다.
     */
    public void playRound() {
        for (Car car : cars) {
            int randomValue = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (randomValue >= FORWARD_CONDITION) {
                car.move();
            }
        }
    }

    /**
     * 전체 게임을 실행한다.
     *
     * @param roundCount 실행할 라운드 수
     */
    public void play(int roundCount) {
        for (int i = 0; i < roundCount; i++) {
            playRound();
        }
    }

    /**
     * 자동차 목록을 반환한다.
     *
     * @return 자동차 목록
     */
    public List<Car> getCars() {
        return cars;
    }
}
