package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars from(String[] carNames) {
        List<Car> carList = Arrays.stream(carNames)
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(carList);
    }

    public List<String> getWinnerNames() {
        int maxLocation = findMaxLocation();

        ArrayList<String> winnerList = new ArrayList<>();
        for (Car car : cars) {
            if(car.getLocation()==maxLocation){
                winnerList.add(car.getName());
            }
        }
        return winnerList;
    }

    private int findMaxLocation(){
        int max=0;
        for (Car car : cars) {
            max = Math.max(car.getLocation(),max);
        }
        return max;
    }
}
