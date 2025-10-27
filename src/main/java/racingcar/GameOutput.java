package racingcar;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Game에서 실행된 레이싱 게임의 결과를 출력하는 역할입니다.
 */
public class GameOutput {

    private static final char PRINT_SIGN = '-';

    /**
     * 각 자동차마다 출력한 기록을 저장하기 위한 HashMap을 만드는 것을 도와주는 helper function 입니다. 이 메소드는 printGame() 내부에서만 쓰여야합니다.
     *
     * @param members      참가자들의 정보를 저장한 Car ArrayList
     * @param printHistory printGame 내부에 정의된 각 자동차의 출력 기록
     */
    private static void printHistorySetter(ArrayList<Car> members,
                                           HashMap<String, String> printHistory) {
        for (Car car : members) { // 더 좋은방법이 있나?
            printHistory.put(car.getName(), "");
        }
    }

    /**
     * Car object에 저장된 데이터를 출력하는걸 도와주는 helper function입니다. 만약, 주어진 차수에 진행했다면, 출력 내용을 위해서 해당하는 자동차의 출력 기록에 진행했다고 업데이트합니다.
     * 이 메소드는 printGame() 내부에서만 쓰여야합니다.
     *
     * @param car          현재 자동차
     * @param curr         현재 차수
     * @param printHistory printGame 내부에 정의된 각 자동차의 출력 기록
     */
    private static void printGameHelper(Car car, int curr, HashMap<String, String> printHistory) {
        String name = car.getName();
        if (car.getHistory().get(curr)) { // 움직였을때 string을 업데이트 한다
            String prev = printHistory.get(name);
            StringBuilder bf = new StringBuilder(prev);
            printHistory.put(name, bf.append(PRINT_SIGN).toString());
        }

        System.out.println(name + " : " + printHistory.get(name));
    }

    /**
     * 경기 전체를 차수별로 출력합니다.
     *
     * @param members  참가자들의 정보를 저장한 Car ArrayList
     * @param attempts 시도 횟수
     */
    public static void printGame(ArrayList<Car> members, int attempts) {

        HashMap<String, String> printHistory = new HashMap<>();
        printHistorySetter(members, printHistory);

        for (int i = 0; i < attempts; i++) {
            for (Car car : members) {
                printGameHelper(car, i, printHistory);
            }
            System.out.println();
        }


    }

    /**
     * 이번 게임의 우승자를 출력합니다. 만약 여러명일 경우, ,(쉼표)를 사용하여 구분합니다.
     *
     * @param winners 우승자들의 이름을 문자열로 가진 String ArrayList
     */
    public static void printWinner(ArrayList<String> winners) {
        System.out.println("최종 우승자 : " + String.join(",", winners));
    }

    /**
     * 이번 게임의 실행 결과를 출력합니다.실행 결과에는 경기 전체와 우승자가 포함되어 있습니다.
     *
     * @param members  참가자들의 정보를 저장한 Car ArrayList
     * @param winners  우승자들의 이름을 문자열오 가진 String ArrayList
     * @param attempts 시도 횟수
     */
    public static void printResult(ArrayList<Car> members,
                                   ArrayList<String> winners, int attempts) {
        System.out.println("실행 결과");
        printGame(members, attempts);
        printWinner(winners);
    }
}
