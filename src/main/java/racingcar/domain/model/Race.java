package racingcar.domain.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.io.Output;
import racingcar.util.RaceConstant;

import java.util.List;

/**
 * 자동차 경주 게임을 관리하는 클래스.
 */
public class Race {
    private List<Car> cars;
    private int count;

    private Race() {}

    private Race(List<Car> cars, int count) {
        this.cars = cars;
        this.count = count;
    }

    /**
     * 경주에 참가하는 자동차 목록을 반환한다.
     *
     * @return 자동차 목록
     */
    public List<Car> getCars() {
        return cars;
    }

    /**
     * 주어진 자동차 이름과 경주 횟수로 경주를 생성한다.
     *
     * @param carNames 자동차 이름 목록
     * @param count 경주 횟수
     * @return 생성된 경주 인스턴스
     */
    public static Race create(List<String> carNames, int count) {
        return new Race(
            carNames.stream()
                .map(Car::create)
                .toList(),
            count
        );
    }

    /**
     * 경주를 시작한다.
     */
    public void start() {
        Output.printMessage(RaceConstant.RESULT_MESSAGE);
        for (int i = 0; i < this.count; i++) {
            race();
        }
    }

    /**
     * 경주의 우승자 목록을 반환한다.
     *
     * @return 우승자 목록
     */
    public List<Car> getWinners() {
        int maxPosition = this.cars.stream()
            .mapToInt(Car::getPosition)
            .max()
            .orElse(0);

        return this.cars.stream()
            .filter(car -> car.getPosition() == maxPosition)
            .toList();
    }

    private void race() {
        this.cars.forEach(car -> {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                car.move();
            }
        });

        Output.printResult(this);
    }
}
