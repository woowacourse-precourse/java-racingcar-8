package racingcar.model;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 경주가 끝난 후 우승자를 판별하는 서비스입니다.
 */

public class WinnerService {
    /**
     * 가장 멀리 이동한 자동차(들)의 이름을 찾아 반환합니다.
     * @param cars 경주가 완료된 Car 리스트
     * @return 우승자 이름 리스트
     */
    public List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxPosition(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0); // 빈 리스트일 경우 0을 반환
    }

}
