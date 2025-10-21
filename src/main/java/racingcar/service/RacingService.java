package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.Car;
import racingcar.service.number.NumberGenerator;
import valid.service.NameValidator;
import valid.service.TryCountValidator;

public class RacingService {

    private static final int MOVE = 4; // 4이상일 경우 전진
    private final NumberGenerator numberGenerator;

    //생성자
    public RacingService(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    //자동차 이름 파싱
    public List<Car> prepareCars(String carNames) {
        List<String> names = NameValidator.parseAndValidate(carNames);
        List<Car> cars = new ArrayList<>(); //Car 객체 목록 생성
        for (String name : names) {
            cars.add(new Car(name));
        }
        return cars;
    }

    //입력한 시도 횟수 문자열 정수로 파싱
    public int parseTryCount(String raw) {
        return TryCountValidator.parsePositiveInt(raw);
    }

    //한 라운드 동안 모든 자동차의 전진 여부를 결정하고 상태를 갱신
    public void moveAll(List<Car> cars) {
        for (Car car : cars) {
            int random = numberGenerator.nextNum();
            if (random >= MOVE) {
                car.move();
            }
        }
    }

    //가장 멀리 간 자동차의 이름을 반환. 공동 우승 가능.
    public List<String> findWinners(List<Car> cars) {
        int max = 0;
        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}