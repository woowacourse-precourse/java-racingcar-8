package racingcar.adaptor;

import static java.lang.System.out;

import racingcar.hexagon.application.RaceInitialization;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class ApplicationInputProvider implements RaceInitializationProvider {

    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TURN_MESSAGE = "시도할 횟수는 몇 회인가요?";

    private final InputLineReader inputReader;
    private final InputLineConverter<Names> namesConverter;
    private final InputLineConverter<Turn> turnConverter;

    public ApplicationInputProvider(InputLineReader inputReader,
                                    InputLineConverter<Names> namesConverter,
                                    InputLineConverter<Turn> turnConverter) {
        this.inputReader = inputReader;
        this.namesConverter = namesConverter;
        this.turnConverter = turnConverter;
    }

    @Override
    public RaceInitialization getInit() {
        out.println(INPUT_CAR_NAMES_MESSAGE);
        InputLine namesInput = inputReader.read();
        Names names = namesConverter.convert(namesInput);

        out.println(INPUT_TURN_MESSAGE);
        InputLine turnInput = inputReader.read();
        Turn turn = turnConverter.convert(turnInput);

        return new RaceInitialization(names, turn);
    }

}
