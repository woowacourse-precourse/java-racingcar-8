package racingcar;

import racingcar.client.RacingCarView;
import racingcar.dto.SetupInput;
import racingcar.io.IOHandler;

public class RacingCarOrchestration {

    private final RacingCarView racingCarView;

    public RacingCarOrchestration(RacingCarView racingCarView) {
        this.racingCarView = racingCarView;
    }


    /**
     * car 받아서 변환
     * 실행 횟수 받기
     * 로직 수행
     * 결과 출력
     * 우승자 출력
     */
    public void run()
    {
        SetupInput input = racingCarView.reqeustSetupInput();

    }
}
