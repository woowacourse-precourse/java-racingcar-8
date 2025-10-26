package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashMap;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        Map<String, Integer> carMap = new HashMap<>();
        String[] names = inputNames.split(",");
        for (String name : names) {
            name = name.trim();
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상에서 5자 이하만 가능합니다.");
            }
            carMap.put(name, 0);
        }

        System.out.println("시도할 회수는 몇회인가요?");
        String inputTry = Console.readLine();
        int tryCount = 0;
        try {
            tryCount = Integer.parseInt(inputTry);
            if (tryCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("자연수만 입력 가능합니다.");
        }

        for (int i = 0; i < tryCount; i++) {
            for (String name : carMap.keySet()) {
                int position = carMap.get(name);
                int moved = moveStep();
                carMap.put(name, position + moved);
                PrintDash(name, carMap.get(name));
            }
            System.out.println();
        }

        StringBuilder nameWinner = new StringBuilder();
        int maxDistance = -1;
        for (String name : carMap.keySet()) {
            if (carMap.get(name) > maxDistance) {
                nameWinner = new StringBuilder(name);
                maxDistance = carMap.get(name);
            } else if (carMap.get(name) == maxDistance) {
                nameWinner.append(", ").append(name);
            }
        }
        System.out.println("최종 우승자 : " + nameWinner.toString());
    }

    private static int moveStep() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        if (randomNumber >= 4) {
            return 1;
        }
        return 0;
    }

    public static void PrintDash(String name, int count) {
        System.out.print(name + " : ");
        for (int i = 0; i < count; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
