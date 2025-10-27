package racingcar;

import camp.nextstep.edu.missionutils.Console;

/**
 * 자동차 경주 애플리케이션의 메인 진입점 클래스.
 * <p>
 * 이 클래스는 사용자로부터 자동차 이름과 시도 횟수를 입력받아
 * {@link RaceController}은 레이싱 로직을 수행해 결과를 반환합니다.
 * 받은 결과를 출력합니다.
 */
public class Application {
    /**
     * 애플리케이션을 실행하여 사용자 입력을 받고 계산 결과를 출력합니다.
     *
     * @param args 프로그램 실행 시 전달되는 인자 (현재 사용되지 않음)
     */
    public static void main(String[] args) {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?\n");
        String tryCountInput = Console.readLine();

        RaceController raceController = new RaceController();
        String winner = raceController.race(carNamesInput, tryCountInput);

        System.out.println("최종 우승자 : " + winner);
    }
}
