package racingcar.racing;

import racingcar.output.Output;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 경주 클래스
 * 경주의 라운드 관리 및 결과 출력을 담당합니다.
 */
public record Racing(List<Car> cars, int totalRound) {

    /**
     * 경주를 시작합니다.
     * 매 라운드마다 자동차들을 이동시키고 결과를 출력합니다.
     * 모든 라운드가 끝나면 우승자를 출력합니다.
     */
    public void start() {
        Output output = new Output();
        output.printExecutionResultHeader();

        for (int currentRound = 1; currentRound <= totalRound; currentRound++) {
            List<String> results = playRound();
            output.printRoundResult(results);
        }

        List<String> winners = findWinners();
        output.printWinners(winners);
    }

    /**
     * 한 라운드를 진행합니다.
     * 모든 자동차를 이동시키고 각 자동차의 결과를 수집합니다.
     *
     * @return 각 자동차의 이동 결과 문자열 리스트
     */
    private List<String> playRound() {
        return cars.stream()
                .map(Car::move)
                .collect(Collectors.toList());
    }

    /**
     * 우승자를 찾습니다.
     * 가장 많이 전진한 자동차들을 찾아 이름을 반환합니다.
     *
     * @return 우승자 이름 리스트
     */
    private List<String> findWinners() {
        int maxStatus = findMaxStatus();
        return cars.stream()
                .filter(car -> car.getStatus() == maxStatus)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    /**
     * 자동차들 중 최대 이동 거리를 찾습니다.
     *
     * @return 최대 이동 거리
     */
    private int findMaxStatus() {
        return cars.stream()
                .mapToInt(Car::getStatus)
                .max()
                .orElse(0);
    }
}
