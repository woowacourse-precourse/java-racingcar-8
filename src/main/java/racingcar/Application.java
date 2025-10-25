package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String inputNames = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputTry = Console.readLine();

        // TODO: 자동차 이름,횟수 입력 검증, 게임 진행, 결과 출력
    }
}
