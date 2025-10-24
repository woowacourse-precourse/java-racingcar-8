package racingcar.valid.input;

import racingcar.parser.CarNameInputParser;
import racingcar.valid.Validator;

import java.util.List;

public class CarNameDuplicateValidator implements Validator {

    @Override
    public void valid(String consoleInput) {
        duplicateCheck(consoleInput);
    }

    private void duplicateCheck(String data) {
        List<String> names = CarNameInputParser.defaultParser(data);

        List<String> distinctNames = getDistinctNames(names);

        if (names.size() != distinctNames.size()) {
            throw new IllegalArgumentException("자동차 이름 중 중복된 이름이 있습니다.");
        }
    }

    private List<String> getDistinctNames(List<String> datas) {
        return datas.stream()
                .map(String::toUpperCase)
                .distinct()
                .toList();
    }
}
