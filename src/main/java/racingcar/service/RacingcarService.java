package racingcar.service;

import racingcar.model.Racingcar;

public class RacingcarService {
    public StringBuilder getResult(String names, String count) {
        if (!names.isEmpty()) {
            if (validCheckCount(count)) {
                Racingcar racingcar = new Racingcar(names);
                StringBuilder sb = new StringBuilder();
                return racingcar.racingProcess(sb, Integer.parseInt(count));
            } else {
                throw new IllegalArgumentException("횟수는 양수만 입력 가능합니다. 입력 값 : " + count);
            }
        } else {
            throw new IllegalArgumentException("자동차는 반드시 하나 이상 있어야 합니다. 입력 값 : " + names);
        }
    }

    private boolean validCheckCount(String count) {
        try {
            int value = Integer.parseInt(count);
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
