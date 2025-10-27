package racingcar.model;

import java.util.List;

public class Cars {
    List<Car> carRepository;

    public Cars(List<String> carNames) {
        makeCars(carNames);
    }

    private void makeCars(List<String> carNames){
        for(String name : carNames){
            carRepository.add(new Car(name));
        }
    }
}
