package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import racingcar.domain.Car;
import racingcar.repository.CarRepository;

public class RacingService {
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int THRESHOLD = 4;
    private final CarRepository carRepository;

    public RacingService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void saveCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            Car car = new Car(carName);
            cars.add(car);
        }
        carRepository.saveAll(cars);
    }

    public void raceRound() {
        List<Car> cars = carRepository.findAll();
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (randomNumber >= THRESHOLD) {
                car.move();
            }
        }
    }

    public List<Car> findCars() {
        return carRepository.findAll();
    }

    public List<Car> findWinners() {
        int max = getMaxPosition();
        return carRepository.findAll().stream()
                .filter(c -> c.getPosition() == max)
                .toList();
    }

    private int getMaxPosition() {
        List<Car> cars = carRepository.findAll();
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
}
