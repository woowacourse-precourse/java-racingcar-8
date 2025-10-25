package racingcar.server.port.in;

import java.util.List;
import racingcar.common.Response;
import racingcar.server.domain.Car;
import racingcar.server.service.CarService;

public class WinnerHandler {
    private final CarService carService;

    public WinnerHandler(CarService carService) {
        this.carService = carService;
    }

    public Response<List<String>> getWinners() {
        return () -> carService.getWinners()
                .stream()
                .map(Car::getName)
                .toList();
    }
}
