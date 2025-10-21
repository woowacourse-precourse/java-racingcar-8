package racingcar.valid;

import java.util.List;

public class CarNameDuplicateValidator {

    public void valid(List<String> names) {
        duplicateCheck(names);
    }

    private void duplicateCheck(List<String> datas) {
        List<String> distinctNames = getDistinctNames(datas);

        if (datas.size() != distinctNames.size()) {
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
