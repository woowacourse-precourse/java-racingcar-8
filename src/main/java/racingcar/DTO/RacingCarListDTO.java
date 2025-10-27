package racingcar.DTO;

import racingcar.Domain.RacingCar;

import java.util.List;

public class RacingCarListDTO {
    private List<RacingCar> racingCarListDTO;

    public RacingCarListDTO(List<RacingCar> racingCarListDTO) {
        this.racingCarListDTO = racingCarListDTO;
    }

    public List<RacingCar> getRacingCarListDTO() {
        return racingCarListDTO;
    }
}
