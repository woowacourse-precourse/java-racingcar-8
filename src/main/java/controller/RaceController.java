package controller;

import domain.Cars;
import domain.Car;

import java.util.List;
import java.util.stream.Collectors;

public class RaceController {

    private final Cars cars;
    private final int totalRound;

    public RaceController(Cars cars, int round){
        this.cars = cars;
        this.totalRound = round;
    }

    public void start() throws IllegalArgumentException {
        for(int i=0;i<totalRound;i++){
            cars.moveForward();
            cars.printCarState();
        }
    }

    public List<Car> checkWinner(){
        int maxDistance = cars.getCarList().stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.getCarList().stream()
                .filter(car -> car.getPosition() == maxDistance)
                .collect(Collectors.toList());
    }
}
