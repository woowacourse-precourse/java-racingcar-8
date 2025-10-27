package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

/**
 * 애플리케이션의 입출력 처리에 대한 계약(contract)을 정의하는 인터페이스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public interface IOHandler {

    String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    String PROMPT_ROUNDS = "시도할 횟수는 몇 회인가요?";
    String RESULTS_HEADER = "\n실행 결과";
    String WINNER_PREFIX = "최종 우승자 : ";

    String readCarNames();

    String readRounds();

    void printResultsHeader();

    void printRoundResult(List<Car> cars);

    void printWinners(List<Car> winners);

}
