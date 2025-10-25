package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 여러 자동차를 관리하는 도메인 클래스
 * 자동차들의 경주를 관리하고 우승자를 결정한다.
 */
public class Cars {
    private final List<Car> cars;
    
    public Cars(List<String> carNames) {
        this.cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 모든 자동차가 전진을 시도한다.
     */
    public void tryMoveAll() {
        cars.forEach(Car::tryMove);
    }
    
    /**
     * 모든 자동차의 현재 위치 문자열을 반환한다.
     * @return 자동차별 위치 문자열 목록
     */
    public List<String> getCarPositionStrings() {
        return cars.stream()
                .map(car -> car.getName() + " : " + car.getPositionString())
                .collect(Collectors.toList());
    }
    
    /**
     * 우승자들의 이름을 반환한다.
     * @return 우승자 이름 목록
     */
    public List<String> getWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
        
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
    
    /**
     * 자동차 목록을 반환한다.
     * @return 자동차 목록
     */
    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}
