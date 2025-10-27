package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.support.NameParser;
import racingcar.support.AttemptsParser;

import java.util.List;

public class GameController {

    public void run() {
        // 1) 입력
        String namesLine = InputView.readCarNames();
        String attemptsLine = InputView.readAttempts();

        // 2) 파싱 및 검증
        List<String> names = NameParser.parseNames(namesLine);       // 빈값/길이/중복 검증
        int attempts = AttemptsParser.parseAttempts(attemptsLine);   // 자연수 검증

        // 3) 아직 게임 로직 없음 — 헤더만 출력
        OutputView.printRunHeader();

        // 다음 단계에서 names → Car 리스트로 매핑, attempts로 라운드 실행 예정
        // System.out.println(names + " / attempts=" + attempts);
    }
}
