package racingcar.interfaces.adapter.inbound.input;

import racingcar.interfaces.adapter.inbound.reader.RequestReader;
import racingcar.interfaces.adapter.inbound.parse.Parser;

import java.util.List;

public class RaceConsoleInput implements RaceInput {
    private final RequestReader requestReader;
    private final Parser<List<String>> carNamesParser;
    private final Parser<Integer> tryCountParser;

    public RaceConsoleInput(RequestReader requestReader, Parser<List<String>> carNamesParser, Parser<Integer> tryCountParser) {
        this.requestReader = requestReader;
        this.carNamesParser = carNamesParser;
        this.tryCountParser = tryCountParser;
    }

    @Override
    public List<String> carsData() {
        String prompt = requestReader.prompt();
        return carNamesParser.parse(prompt);
    }

    @Override
    public int tryCountData() {
        String prompt = requestReader.prompt();
        return tryCountParser.parse(prompt);
    }
}
