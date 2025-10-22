package racingcar.server.service;

import java.util.List;
import racingcar.server.domain.Car;
import racingcar.server.port.out.GeneratorNumber;

public class PlayService {
    private final CarService carService;
    private final GeneratorNumber generatorNumber;


    public PlayService(CarService carService, GeneratorNumber generatorNumber) {
        this.carService = carService;
        this.generatorNumber = generatorNumber;
    }
    public void play() {
        List<Car> cars = carService.findAll();
        List<Integer> positions = generatorNumber.getList(cars.size());

        for (int i = 0; i <cars.size() ; i++) {
            cars.get(i).move(positions.get(i));
        }
        carService.save(cars);
    }

}
