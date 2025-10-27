package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.*;

public class Application {
    public static void main(String[] args) {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carName = Console.readLine();

        //1. 자동차 이름 입력
        List<String> carNames = registerRacingCar(carName);

        // 2. 시도 횟수 입력 및 검증
        System.out.println("시도할 횟수는 몇 회인가요?");
        int tryCount = validateTryCount(Console.readLine());

        // 자동차별 이동 거리를 저장하는 Map
        Map<String, Integer> carPositions = new HashMap<>();
        for (String name : carNames) {
            carPositions.put(name, 0);
        }

        // 3. 경주 진행 및 실시간 중계
        System.out.println("\n실행 결과");
        raceAndDisplay(carNames, carPositions, tryCount);

        // 4. 우승자 발표
        announceWinners(carPositions);

    }

    // 1. 자동차 이름 입력
    private static List<String> registerRacingCar(String carName) {

        String[] names = carName.split(",");
        List<String> carNames = new ArrayList<>();

        for (String name : names) {
            String trimmedName = name.trim();
            validateCarName(trimmedName, carNames);
            carNames.add(trimmedName);
        }

        return carNames;
    }

    // 1-1. 자동차 이름 검증
    private static void validateCarName(String carName, List<String> registeredCars) {
        if (carName == null || carName.isEmpty()) {
            throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
        }

        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }

        if (registeredCars.contains(carName)) {
            throw new IllegalArgumentException("중복된 자동차 이름은 허용되지 않습니다.");
        }
    }

    // 2. 시도 횟수 입력 및 검증
    private static int validateTryCount(String tryCount) {
        if (tryCount == null || tryCount.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        int count;
        try {
            count = Integer.parseInt(tryCount.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return count;
    }

    // 2-1. 자동차 이동 담당
    private static void raceAndDisplay(List<String> carNames, Map<String, Integer> carPositions, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            moveAllCars(carNames, carPositions);
            displayRaceProgress(carNames, carPositions);
            System.out.println();
        }
    }

    // 2-2. 모든 자동차 이동
    private static void moveAllCars(List<String> carNames, Map<String, Integer> carPositions) {
        for (String carName : carNames) {
            int randomValue = Randoms.pickNumberInRange(0, 9);  // 각 자동차마다 새로운 랜덤값
            if (randomValue >= 4) {
                carPositions.put(carName, carPositions.get(carName) + 1);
            }
        }
    }

    // 3. 실시간 경기 중계
    private static void displayRaceProgress(List<String> carNames, Map<String, Integer> carPositions) {
        for (String carName : carNames) {
            int position = carPositions.get(carName);
            System.out.println(carName + " : " + "-".repeat(position));
        }
    }

    // 4. 우승자 발표
    private static void announceWinners(Map<String, Integer> carPositions) {
        // 최대 이동 거리 찾기
        int maxDistance = Collections.max(carPositions.values());

        // 최대 거리를 이동한 자동차들 찾기
        List<String> winners = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : carPositions.entrySet()) {
            if (entry.getValue() == maxDistance) {
                winners.add(entry.getKey());
            }
        }

        // 우승자 출력
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }


}
