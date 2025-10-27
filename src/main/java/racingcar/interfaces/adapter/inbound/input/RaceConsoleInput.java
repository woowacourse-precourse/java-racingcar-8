package racingcar.interfaces.adapter.inbound.input;

import racingcar.domain.car.Name;
import racingcar.domain.race.RaceExecutor;
import racingcar.interfaces.adapter.inbound.reader.RequestReader;
import racingcar.interfaces.adapter.inbound.parse.Parser;

import java.util.List;

public class RaceConsoleInput {
    private final RequestReader requestReader;
    private final Parser<List<Name>> carNamesParser;
    private final Parser<RaceExecutor> raceExecutorParser;

    public RaceConsoleInput(RequestReader requestReader, Parser<List<Name>> carNamesParser, Parser<RaceExecutor> raceExecutorParser) {
        this.requestReader = requestReader;
        this.carNamesParser = carNamesParser;
        this.raceExecutorParser = raceExecutorParser;
    }

    public List<Name> carsData() {
        String prompt = requestReader.prompt();
        return carNamesParser.parse(prompt);
    }

    public RaceExecutor raceExecutorData() {
        String prompt = requestReader.prompt();
        return raceExecutorParser.parse(prompt);
    }
}
