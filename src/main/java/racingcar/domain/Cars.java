package racingcar.domain;

import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> names) {
        validateNames(names);
        this.cars = createCars(names);
    }

    private void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 1개 이상이어야 합니다");
        }
    }

    private List<Car> createCars(List<String> names) {
        return names.stream()
                .map(name -> new Car(name))
                .toList();
    }

    public void moveAll(List<Integer> randomValues) {
        if(randomValues.size() != cars.size()) {
            throw new IllegalArgumentException("랜덤 값의 개수와 자동차의 개수가 일치하지 않습니다.");
        }
        for(int i = 0; i < cars.size(); i++) {
            cars.get(i).move(randomValues.get(i));
        }
    }

    public int getMaxPosition() {
        return cars.stream().mapToInt(Car::getPosition).max().orElse(0);
    }

    public List<String> getWinners(){
        int maxPosition = getMaxPosition();
        return cars.stream().filter(car -> car.isWinner(maxPosition)).map(Car::getName).toList();
    }


    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

}
