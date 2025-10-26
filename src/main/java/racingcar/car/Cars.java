package racingcar.car;

import racingcar.move.Move;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static racingcar.errorMessage.CarErrorMessage.DUPLICATE_CAR_NAME;
import static racingcar.car.CarConstants.CAR_NAME_DELIMITER;

public class Cars {
    private final List<Car> cars;
    private final Set<String> carNames;
    private final Move move;

    public Cars(Move move) {
        cars = new ArrayList<>();
        carNames = new HashSet<>();
        this.move = move;
    }

    public void createCars(String carNamesInput) {
        String [] carNames = carNamesInput.split(CAR_NAME_DELIMITER);
        int order = 0;

        for(String carName : carNames) {
            validateDuplicateCarName(carName);
            cars.add(new Car(carName, order++, move));
        }
    }

    public List<CarScoreInfo> racingOneChapter() {
        List<CarScoreInfo> carsCarScoreInfos = new ArrayList<>();

        for(Car car : cars) {
            CarScoreInfo nowCarCarScoreInfo = car.move();
            carsCarScoreInfos.add(nowCarCarScoreInfo);
        }

        return carsCarScoreInfos;
    }

    private void validateDuplicateCarName (String carName){
        if(carNames.contains(carName)) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME);
        }
        carNames.add(carName);
    }

}
