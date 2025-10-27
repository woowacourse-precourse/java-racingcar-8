package racingcar.adaptor;

import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;

public class NamesConverter implements InputLineConverter<Names> {
    private static final String DELIMITER = ",";

    @Override
    public Names convert(InputLine line) {
        String value = line.value();

        String[] parts = value.split(DELIMITER, -1);

        return map(parts);
    }

    private static Names map(String... parts) {
        Names names = new Names();

        for (String part : parts) {
            Name name = new Name(part);
            names = names.add(name);
        }
        return names;
    }
}
