package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class Cars {
    private final List<Car> cars;

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars from(String[] carNames) {
        List<Car> carList = Arrays.stream(carNames)
                .map(Car::new)
                .collect(Collectors.toList());
        return new Cars(carList);
    }

    public void playSingleRound() {
        for (Car car : cars) {
            int randomNumber = pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            car.moveIf(randomNumber);
        }
    }

    public List<String> getCarStatuses() {
        return cars.stream()
                .map(Car::printStatus)
                .collect(Collectors.toList());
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
