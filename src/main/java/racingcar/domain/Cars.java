package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private List<Car> cars = new ArrayList<>();

    public Cars(String carsInput) {
        String[] carList = carsInput.strip().split(",");
        for (String carName : carList) {
            Car car = new Car(carName.strip());
            cars.add(car);
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> getWinnerNames() {
        int maxPosition = findMaxPosition();

        List<String> winnerNames = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winnerNames.add(car.getName());
            }
        }
        return winnerNames;
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

}
