package racingcar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Cars {
    private final List<Car> cars;
    
    private Cars(List<Car> cars) {
        this.cars = cars;
    }
    
    public static Cars from(List<String> names) {
        validateDuplicateNames(names);
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return new Cars(cars);
    }
    
    private static void validateDuplicateNames(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }
    
    public void moveAll(List<Integer> randomValues) {
        if (randomValues.size() != cars.size()) {
            throw new IllegalArgumentException("무작위 값의 개수가 자동차 개수와 일치하지 않습니다.");
        }
        
        for (int i = 0; i < cars.size(); i++) {
            cars.get(i).move(randomValues.get(i));
        }
    }
    
    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
    
    public int getMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
    
    public List<String> getWinners() {
        int maxPosition = getMaxPosition();
        List<String> winners = new ArrayList<>();
        
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        
        return winners;
    }
}