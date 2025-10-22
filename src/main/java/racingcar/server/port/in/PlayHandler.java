package racingcar.server.port.in;

import java.util.List;
import racingcar.common.Response;
import racingcar.server.domain.Car;
import racingcar.server.service.CarService;
import racingcar.server.service.PlayService;

public class PlayHandler {
    private final CarService carService;
    private final PlayService playService;
    public PlayHandler(CarService carService, PlayService playService) {
        this.carService = carService;
        this.playService = playService;
    }


    public Response<List<CarResponseDto>> getCars(){
        playService.play();
        List<Car> cars = carService.findAll();
        return ()->cars.stream()
                .map(x->new CarResponseDto(x.getName(), x.getPositionValue()))
                .toList();
    }
}
