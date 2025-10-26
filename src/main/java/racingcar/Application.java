package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {

        // 자동차 이름 입력
        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        String carNamesInputRaw = Console.readLine();

        // null 또는 공백만 입력
        if (carNamesInputRaw == null || carNamesInputRaw.trim().isEmpty()) {
            throw new IllegalArgumentException("carNamesInput.empty");
        }

        String carNamesInput = carNamesInputRaw.trim();

        // 콤마/공백만 들어온 경우도 empty로 처리 (예: ",,,", " , , ")
        String onlyCommasAndSpacesRemoved = carNamesInput.replace(",", "").trim();
        if (onlyCommasAndSpacesRemoved.isEmpty()) {
            throw new IllegalArgumentException("carNamesInput.empty");
        }

        //이름 파싱 및 검증
        String[] rawCarNames = carNamesInput.trim().split(",");
        Map<String, Integer> carMap = new LinkedHashMap<>();
        Set<String> seen = new HashSet<>();
        for (String rawCarName : rawCarNames) {
            String carName = rawCarName.trim();
            if (carName.isEmpty()) {
                throw new IllegalArgumentException("carNamesInput.empty");
            }
            if (carName.length() > 5) {
                throw new IllegalArgumentException("carNamesInput.too_long");
            }
            if (!seen.add(carName)) {
                throw new IllegalArgumentException("carNamesInput.duplicate");
            }
            carMap.put(carName, 0);
        }

        //경기 횟수 입력
        System.out.println("시도할 횟수는 몇 회인가요?");
        String attemptsInput = Console.readLine();

        //횟수 입력값 validation
        if (attemptsInput == null || attemptsInput.trim().isEmpty()) {
            throw new IllegalArgumentException("attemptsInput.empty");
        } else if (!attemptsInput.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("attemptsInput.number");
        }

        int attempts = Integer.parseInt(attemptsInput);
        if (attempts < 0) {
            throw new IllegalArgumentException("attemptsInput.lt.0");
        } else if (attempts == 0) {
            System.out.println("\n시도 횟수가 0회입니다.");
        }
        //실행 및 결과 출력
        System.out.println("\n실행 결과");
        for (int i = 0; i < attempts; i++) {
            for (String carName : carMap.keySet()) {
                int r = Randoms.pickNumberInRange(0, 9);
                if (r >= 4) {
                    carMap.put(carName, carMap.get(carName) + 1);
                }

                //현재 누적 이동 거리만큼 '-'출력
                int travel = carMap.get(carName);
                System.out.print(carName + " : ");
                for (int k = 0; k < travel; k++) {
                    System.out.print("-");
                }
                System.out.println();
            }
            System.out.println();
        }
        //최종 우승자 구하기
        int maxTravel = carMap.values()
                .stream()
                .max(Integer::compareTo)
                .orElse(0); // <- 비어있어도 0

        if (maxTravel == 0) {
            System.out.println("최종 우승자 : "); // 빈칸
            return;
        }

        List<String> winners = carMap.entrySet()
                .stream()
                .filter(e -> e.getValue() == maxTravel)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
