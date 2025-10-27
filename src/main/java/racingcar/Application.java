package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Application {

    public static void main(String[] args) {
        List<String> carNames = inputCarNames();
        int tryCount = inputTryCount();
        Map<String, Integer> racing = resetMovementHistory(carNames);

        System.out.println("\n실행결과");

        runRacing(carNames, tryCount, racing);
        printWinners(racing);
    }
    //자동차 이름 입력 받기
    private static List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        List<String> carNames = Arrays.stream(input.split(","))
                                      .map(String::trim)
                                      .toList();

        if (carNames.isEmpty() || carNames.contains("")) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }

        for(String carName : carNames) {
            if(carName.length() > 5 ) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }

        Set<String> carNamesSet = new HashSet<>(carNames);
        if (carNamesSet.size() != carNames.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }

        return carNames;
    }

    //시도할 횟수 입력 받기
    private static int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        try {
            int tryCount = Integer.parseInt(input);

            if (tryCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return tryCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수만 입력할 수 있습니다.");
        }
    }

    //각 자동차별 이동 횟수 초기화
    private static Map<String, Integer> resetMovementHistory(List<String> carNames) {
        Map<String, Integer> racing = new HashMap<>();
        for (String car : carNames) {
            racing.put(car, 0);
        }
        return racing;
    }

    //경주 실행
    private static void runRacing (List<String> carNames, int tryCount, Map<String, Integer> racing)  {
        for (int i = 0; i < tryCount; i++) {
            moveCar(carNames, racing);
            System.out.println();
        }
    }

    //한 차수마다 자동차 이동시키기
    private static void moveCar(List<String> carNames, Map<String, Integer> racing)  {
        for (String car : carNames) {
            moveCarForward(car, racing);
            printRacing(car, racing);
        }
    }

    //만약 랜덤숫자가 4이상이면 전진
    private static void moveCarForward(String car, Map<String, Integer> racing) {
        int moveNum = Randoms.pickNumberInRange(0, 9);
        if (moveNum >= 4) {
            racing.put(car, racing.get(car) + 1); //하나씩 이동
        }
    }

    //한 차수 끝나면 진행 상황 출력
    private static void printRacing(String car, Map<String, Integer> racing) {
        System.out.println(car + " : " + "-".repeat(racing.get(car)));
    }

    //경주 종료후 최종 우승자 출력
    private static void printWinners(Map<String, Integer> racing) {
        int moveMax = Collections.max(racing.values());
        List<String> winners = new ArrayList<>();
        for (String car : racing.keySet()) {
            if (racing.get(car) == moveMax) {
                winners.add(car);
            }
        }
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
