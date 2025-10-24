package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RaceController {
    public String race(String carNames, String tryCountInput) {
        String requiredFormat = "^([a-z]{1,5}(,[a-z]{1,5})+)$";

        boolean isValidFormat = carNames.matches(requiredFormat);
        if(!isValidFormat) {
            throw new IllegalArgumentException();
        }

        try {
            int tryCount = Integer.parseInt(tryCountInput);
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }

        return "";
    }
}
