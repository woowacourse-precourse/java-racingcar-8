package racingcar.model;

import java.util.ArrayList;
import java.util.List;
import racingcar.util.ExceptionMessages;

public class RacingCars {

    private List<Car> carList = new ArrayList<>();

    public RacingCars(List<String> carNameList) {
        listToCars(carNameList);
        checkCarListSize();
    }

    public void playRound(RandomNumberMaker randomNumberMaker) {
        for (Car car : this.carList) {
            int randomNumber = randomNumberMaker.getRandomNumber();
            car.moveForward(randomNumber);
        }
    }

    private void listToCars(List<String> carNameList) {
        List<Car> carList = new ArrayList<>();
        for (String carName : carNameList) {
            Car car = new Car(carName);
            this.carList.add(car);
        }
    }

    private void checkCarListSize() {
        if (this.carList.size() < 2) {
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get() + ExceptionMessages.ONLY_ONE_CAR.get());
        }
    }

    public List<Car> winner() {
        int maxMove = this.carList.stream()
                .mapToInt(Car::getMoveNumber)
                .max()
                .orElse(0);

        return this.carList.stream()
                .filter(car -> car.getMoveNumber() == maxMove)
                .toList();
    }

    public List<Car> getCarList() {
        return carList;
    }
}
