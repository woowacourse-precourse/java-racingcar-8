package racingcar;


public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RacingCarOrchestration orchestration
            = RacingCarOrchestrationFactory.createConsoleAndRandomRacingCarOrchestration();

        orchestration.run();
    }
}
