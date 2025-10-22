package racingcar.server.port.in;

import racingcar.common.CarResponse;

public record CarResponseDto(String name, int position) implements CarResponse {

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPosition() {
        return position;
    }
}
