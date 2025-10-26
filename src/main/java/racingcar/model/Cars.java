package racingcar.model;

import racingcar.dto.CarStatementDTO;

import java.util.ArrayList;
import java.util.List;

/**
 * 전체 자동차를 관리하는 클래스입니다.
 */
public class Cars {
    private List<Car> cars;

    /**
     * 자동차의 이름들을 입력받아, 객체를 생헝합니다.
     *
     * @param carNames 자동차 이름 리스트
     * @throws IllegalArgumentException 전체 자동차가 1대 이하이거나, 중복되는 이름의 자동차가 존재하면 발생합니다.
     */
    public Cars(List<String> carNames) {
        validate(carNames);
        this.cars = carNames.stream()
                .map(Car::new)
                .toList();
    }

    public List<Car> getCars() {
        return this.cars;
    }

    private void validate(List<String> carNames) {
        if (carNames.size() <= 1) {
            throw new IllegalArgumentException("자동차는 2대 이상");
        }

        long uniqueNameCount = carNames.stream().distinct().count();
        if (uniqueNameCount != carNames.size()) {
            throw new IllegalArgumentException("중복 이름 불가");
        }
    }

    /**
     * 전체 자동차의 움직임을 제어합니다.
     * 0~9까지 랜덤 숫자에 의해 움직임이 결정됩니다.
     *
     * @param numberGenerator 랜덤 숫자 생성기
     */
    public void moveAll(NumberGenerator numberGenerator) {
        cars.stream()
                .forEach(car -> car.moveOrPause(numberGenerator));
    }

    public List<Integer> getAllDistance() {
        return cars.stream()
                .map(Car::getDistance)
                .toList();
    }

    /**
     * 최종 우승자의 이름을 반환합니다.
     * 공동 우승자의 경우를 고려하여, 최대 주행거리를 기준으로 필터링 후, 리스트의 형태로 반환합니다.
     *
     * @return 우승자 이름 리스트
     */
    public List<String> winner() {
        int maxDistance = cars.stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getDistance() == maxDistance)
                .map(Car::getName)
                .toList();
    }

    /**
     * 이름과 현재 주행 거리를 반환합니다.
     * View에게 보내기 위해, DTO를 이용합니다.
     *
     * @return DTO꼴의 리스트
     */
    public List<CarStatementDTO> getStatements() {
        return cars.stream()
                .map(car -> new CarStatementDTO(car.getName(), car.getDistance()))
                .toList();
    }
}
