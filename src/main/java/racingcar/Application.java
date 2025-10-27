package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,), 기준으로 구분");

        String carNames = Console.readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCount = Console.readLine();
        int tryNum = Integer.parseInt(tryCount);

        System.out.println("실행 결과");
        for(int i = 0; i < tryNum; i++) {


        }
    }

    public void moveFront(Car car) {
        int random = Randoms.pickNumberInRange(0, 9);

        if (random >= 4) {
            car.moveFront();
        }
    }
}
