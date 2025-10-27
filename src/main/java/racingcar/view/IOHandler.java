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

    /**
     * 자동차 이름 입력을 요청하고, 사용자가 입력한 이름을 반환한다.
     *
     * @return 쉼표로 구분된 자동차 이름 문자열
     */
    String readCarNames();

    /**
     * 시도할 횟수 입력을 요청하고, 사용자가 입력한 횟수를 반환한다.
     *
     * @return 사용자가 입력한 시도 횟수 문자열
     */
    String readRounds();

    /**
     * "실행 결과" 헤더를 출력한다.
     */
    void printResultsHeader();

    /**
     * 한 라운드의 실행 결과를 출력한다.
     *
     * @param cars 현재 자동차들의 상태 리스트
     */
    void printRoundResult(List<Car> cars);

    /**
     * 최종 우승자 목록을 출력한다.
     *
     * @param winners 우승자 자동차들의 리스트
     */
    void printWinners(List<Car> winners);

}
