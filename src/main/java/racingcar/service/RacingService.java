package racingcar.service;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.view.Output;

import java.util.stream.Stream;

public class RacingService {
    Output outputView = new Output();

    public void runRace(Cars cars, String tryCount) {
        System.out.println("실행 결과");
        for (int i = 0; i < Integer.parseInt(tryCount); i++) {
            cars.moveAll();
            outputView.printMoveStatus(cars.getCars());
        }
    }

    public Stream<Car> getWinners(Cars cars) {
        int maxPosition = cars.getMaxPosition();
        return cars.getCars().stream().filter(car -> car.getPosition() == maxPosition);
    }
}
