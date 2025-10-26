package racingcar.support;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public final class NameValidator {
    private static final int MAX_LEN = 5;
    private static final Pattern ALLOED_NAME = Pattern.compile("[a-zA-Z0-9가-힣]+");

    public NameValidator() {}

    public List<String> parseAndValidate(String inputStr) {

        List<String> carList = tokenize(inputStr);
        validateNonEmpty(carList);
        validateNameRule(carList);
        validateNameDuplicate(carList);

        return carList;
    }

    private List<String> tokenize(String inputStr) {
        String[] splitStr = inputStr.split(",");
        List<String> outList = new ArrayList<>(splitStr.length);
        for (String s : splitStr) {
            outList.add(s.trim());
        }
        return outList;
    }

    private void validateNonEmpty(List<String> carList) {
        if (carList.isEmpty())
            throw new IllegalArgumentException("경주할 자동차는 1대 이상이어야 합니다.");

        for (String c : carList) {
            if (c.isEmpty())
                throw new IllegalArgumentException("자동차 이름이 빈 문자열이어서는 안됩니다.");
        }
    }

    private void validateNameRule(List<String> carList) {
        for (String c : carList) {
            if (c.length() > 5)
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
            if (!ALLOED_NAME.matcher(c).matches())
                throw new IllegalArgumentException("자동차 이름은 한글/영문자/숫자로만 이루어져야 합니다.");
        }
    }

    private void validateNameDuplicate(List<String> carList) {
        Set<String> names = new HashSet<>();
        for (String c : carList) {
            if (!names.add(c))
                throw new IllegalArgumentException("자동차 이름은 중복되어서는 안됩니다.");
        }
    }
}
