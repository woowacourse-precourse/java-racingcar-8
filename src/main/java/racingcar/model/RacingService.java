package racingcar.model;

import racingcar.exception.ExceptionMessage;

import java.util.Comparator;
import java.util.List;

public class RacingService {

    private List<Car> carList;

    public void initCarList(List<String> carNameList) {
        validate(carNameList);
        carList = carNameList.stream()
                .map(Car::new)
                .toList();
    }

    public List<Car> getCarList() {
        return carList;
    }

    /**
     * Car 클래스의 필드를 직접 제어하기 위한 테스트용 메소드
     */
    public void setCarList(List<Car> carList) {
        this.carList = carList;
    }

    public void race() {
        carList.forEach(Car::forward);
    }

    public Integer findMaxForwardCount() {
        Car firstWinner = carList.stream()
                .max(compareByForwardCount())
                .orElseThrow(() -> new IllegalArgumentException(ExceptionMessage.WINNERS_NOT_EXIST));
        return firstWinner.getForwardCount();
    }

    public List<String> findWinners(Integer maxForwardCount) {
        return carList.stream()
                .filter(car -> car.getForwardCount().equals(maxForwardCount))
                .map(Car::getName)
                .toList();
    }

    private void validate(List<String> carNameList) {
        if (carNameList.size() != carNameList.stream().distinct().count()) {
            throw new IllegalArgumentException(ExceptionMessage.CAR_NAME_DUPLICATE);
        }
    }

    private static Comparator<Car> compareByForwardCount() {
        return Comparator.comparing(Car::getForwardCount);
    }
}
