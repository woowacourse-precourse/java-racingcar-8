package racingcar.dto;

import java.util.List;
import racingcar.entity.RacingCar;

public record RacingCars(
    List<RacingCar> value
) {
    public RacingCars{
        if(value == null || value.isEmpty()){
            throw new IllegalArgumentException("invalid RacingCars");
        }
    }

    public static RacingCars create(List<RacingCar> value) {
        return new RacingCars(value);
    }

}
