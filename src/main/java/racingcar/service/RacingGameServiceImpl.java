package racingcar.service;

import racingcar.service.RacingGameService;

import java.util.List;

public class RacingGameServiceImpl implements RacingGameService {

    @Override
    public List<String> parseNames(String rawNames) {
        // RED 단계: 아직 구현하지 않는다 (의도적으로 실패 유도)
        throw new UnsupportedOperationException("parseNames not implemented yet");
    }
}
