package racingcar.domain;

import java.util.List;

/**
 * 자동차(Car) 객체 생성을 책임지는 팩토리 인터페이스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public interface CarFactory {

    /**
     * 쉼표로 구분된 자동차 이름 문자열을 입력받아 Car 객체 리스트를 생성한다.
     *
     * @param carNames 쉼표로 구분된 자동차 이름들
     * @return 생성된 Car 객체 리스트
     */
    List<Car> createCarsFromNames(String carNames);
}
