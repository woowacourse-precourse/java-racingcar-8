package racingcar.dto;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.stream.Collectors;

public class RoundResultDto {
    private final List<String> results; // ex: {"pobi : --", "crong : ---"}

    public RoundResultDto(List<String> results) {
        this.results = results;
    }

    public static RoundResultDto from(Cars cars) {
        List<String> results = cars.getCars().stream()
                .map(car -> car.getName() + " : " + "-".repeat(car.getPosition()))
                .collect(Collectors.toList());
        return new RoundResultDto(results);
    }

    public List<String> getResults() {
        return results;
    }
}
