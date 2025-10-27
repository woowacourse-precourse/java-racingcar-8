package racingcar.model;

import racingcar.util.RandomNumberGenerator;
import racingcar.util.RandomNumberGeneratorInterface;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private static final RandomNumberGeneratorInterface randomNumberGenerator;
    private final List<Car> cars;
    private final int roundCount;
    private int currentRound;
    private int leadPosition;
    private List<Car> leads;

    private RacingGame(List<String> names, int roundCount, RandomNumberGeneratorInterface randomNumberGenerator) {
        this.cars = createCars(names);
        this.roundCount = roundCount;
        this.currentRound = 0;
        this.leadPosition = 0;
        this.leads = new ArrayList<>();
    }

    static {
        randomNumberGenerator = new RandomNumberGenerator();
    }

    private List<Car> createCars(List<String> names) {
        List<Car> carList = new ArrayList<>();
        for (String name : names) {
            carList.add(Car.createCar(name));
        }
        return carList;
    }

    public static RacingGame createGame(List<String> names, int roundCount, RandomNumberGeneratorInterface randomNumberGenerator) {
        return new RacingGame(names, roundCount, randomNumberGenerator);
    }

    public static RacingGame createGame(List<String> names, int roundCount) {
        return new RacingGame(names, roundCount, new RandomNumberGenerator());
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public void playRound() {
        for (Car car : cars) {
            int randomValue = randomNumberGenerator.generate();
            car.move(randomValue);
        }
        updateLeadPosition();
        updateLeads();
        updateCurrentRound();
    }

    public List<Car> getWinners() {
        if (roundCount == currentRound)
            return new ArrayList<>(leads);
        else {
            throw new IllegalStateException("game is not ended");
        }
    }

    public List<Car> getLeads() {
        return new ArrayList<>(leads);
    }

    public int getLeadPosition() {
        return leadPosition;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    void updateLeads() {
        this.leads = getCarsAtLeadPosition(leadPosition);
    }

    void updateLeadPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        this.leadPosition = maxPosition;
    }

    void updateCurrentRound() {
        this.currentRound++;
    }

    private List<Car> getCarsAtLeadPosition(int position) {
        List<Car> result = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == position) {
                result.add(car);
            }
        }
        return result;
    }
}
