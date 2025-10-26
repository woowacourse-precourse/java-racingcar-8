package racingcar.interfaces.adapter.inbound.input;

import racingcar.domain.car.Name;
import racingcar.domain.race.TryCount;
import racingcar.interfaces.adapter.inbound.reader.RequestReader;
import racingcar.interfaces.adapter.inbound.parse.Parser;

import java.util.List;

public class RaceConsoleInput {
    private final RequestReader requestReader;
    private final Parser<List<Name>> carNamesParser;
    private final Parser<TryCount> tryCountParser;

    public RaceConsoleInput(RequestReader requestReader, Parser<List<Name>> carNamesParser, Parser<TryCount> tryCountParser) {
        this.requestReader = requestReader;
        this.carNamesParser = carNamesParser;
        this.tryCountParser = tryCountParser;
    }

    public List<Name> carsData() {
        String prompt = requestReader.prompt();
        return carNamesParser.parse(prompt);
    }

    public TryCount tryCountData() {
        String prompt = requestReader.prompt();
        return tryCountParser.parse(prompt);
    }
}
