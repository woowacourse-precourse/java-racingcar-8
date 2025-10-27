package racingcar.service;

import racingcar.model.Racingcar;

public class RacingcarService {
    public StringBuilder getResult(String names, int count) {
        // 유효성 검증 필요
        Racingcar racingcar = new Racingcar(names);
        StringBuilder sb = new StringBuilder();
        return racingcar.racingProcess(sb, count);
    }
}
