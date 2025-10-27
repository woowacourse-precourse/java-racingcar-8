package racingcar;

import racingcar.domain.service.RaceService;

public class Application {
    /**
     * 애플리케이션을 실행한다.
     *
     * @param args 명령줄 인자
     */
    public static void main(String[] args) {
        new RaceService().startRace();
    }
}
