package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {

    }

    //자동차의 이름을 읽는 함수
    public static String readCarName() {
        return Console.readLine();
    }

    //시도 횟수 입력을 읽는 함수
    public static String readRoundCount() {
        return Console.readLine();
    }

    //출력함수부, 현재 라운드에 따른 각 자동차 name과 position을 출력
    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + car.getPositions());
        }
        System.out.println();
    }

    //최종 우승자를 출력
    public static void printWinners(List<String> winnerName) {
        String winner = String.join(", ", winnerName);
        System.out.println("최종 우승자 : " + winner);
    }
}
