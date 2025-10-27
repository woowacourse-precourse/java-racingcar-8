package racingcar.parser;

import java.util.Arrays;
import java.util.List;
import racingcar.model.RacingCar;
import racingcar.model.SimpleRacing;
import racingcar.util.reader.dto.RacingInputDto;

public class Parser {

    public SimpleRacing parse(RacingInputDto racingInputDto) {
        return new SimpleRacing(
                toCarList(racingInputDto.carNames()),
                Integer.parseInt(racingInputDto.attemptCount())
        );
    }

    private List<RacingCar> toCarList(String input) {
        return parseCarName(input)
                .stream()
                .map(RacingCar::new)
                .toList();
    }

    private List<String> parseCarName(String input) {
        return Arrays.stream(input.split(","))
                .toList();
    }

}
