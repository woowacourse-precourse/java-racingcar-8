package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.support.NameParser;

import java.util.List;

public class GameController {

    public void run() {
        // 1) 입력
        String namesLine = InputView.readCarNames();
        String attemptsLine = InputView.readAttempts();

        // 2) 이름 파싱 + 기본 검증 (빈값/길이)
        List<String> names = NameParser.parseNames(namesLine);

        // 아직 시도 횟수 검증/실행 로직은 다음 단계에서 진행
        OutputView.printRunHeader();

        // (디버그/확인용 주석: 실제 출력은 다음 단계에서 라운드 결과로 대체 예정)
        // System.out.println(names);
    }
}
