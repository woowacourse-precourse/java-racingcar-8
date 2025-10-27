package racingcar.domain.event;

import racingcar.domain.dto.CarStatusDto;

import java.util.List;

public class OneRoundFinishEvent {

    private final List<CarStatusDto> carStatusDtos;

    public OneRoundFinishEvent(List<CarStatusDto> carStatusDtos) {
        this.carStatusDtos = carStatusDtos;
    }

    public List<CarStatusDto> getCarStatusDtos() {
        return List.copyOf(carStatusDtos);
    }
}
