package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Racing Car Game의 실행 진입점 클래스.
 * 사용자 입력을 받고, 게임 진행 및 결과 출력을 담당한다.
 */
public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        ResultView resultView = new ResultView();

        // 사용자로부터 자동차 이름 목록과 시도 횟수를 입력받음
        List<String> carNames = inputView.getCarNames();
        int attempts = inputView.getAttempts();

        // 경주 게임 초기화
        RacingGame racingGame = new RacingGame(carNames);
        resultView.printResultTitle();

        // 각 시도마다 모든 자동차 이동 후 결과 출력
        for (int i = 0; i < attempts; i++) {
            racingGame.moveAllCars();
            resultView.printRoundResult(racingGame.getCars());
        }

        // 최종 우승자 계산 및 출력
        List<String> winners = racingGame.getWinners();
        resultView.printWinners(winners);
    }
}



/**
 * 사용자 입력을 담당하는 클래스.
 * 자동차 이름과 시도 횟수를 입력받는다.
 */
class InputView {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * 자동차 이름 입력 메서드.
     * 쉼표(,) 기준으로 이름을 구분하여 List로 반환.
     */
    public List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        return List.of(input.split(","))
                .stream()
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * 시도 횟수 입력 메서드.
     * 숫자가 아닐 경우 예외 발생.
     */
    public int getAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = scanner.nextLine().trim();