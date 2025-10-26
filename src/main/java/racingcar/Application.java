package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Application {
    static int attemptCount = 0;
    static String[] carNameArray;
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        // 사용자로부터 자동차 이름들을 쉼표로 구분하여 입력받기
        String carNames = Console.readLine().trim();
        carNameArray = carNames.split(",");

        // 사용자로부터 시도 횟수 입력받기
        System.out.println("시도할 횟수는 몇 회인가요?");
        attemptCount = Integer.parseInt(Console.readLine());

        runRacingcar();
    }

    public static void runRacingcar() {
        // 자동차 객체들을 초기화
        Car[] cars = new Car[carNameArray.length];
        for (int i = 0; i < cars.length; i++) {
            cars[i] = new Car(carNameArray[i], 0);
        }

        // 입력받은 시도 횟수만큼 경주 진행
        for (int i = 0; i < attemptCount; i++) {
            // 각 라운드마다 모든 자동차의 전진 여부 결정
            for (int j = 0; j < carNameArray.length; j++) {
                cars[j].move();
                // 각 라운드 결과 출력
                System.out.println(cars[j].status());
            }
            System.out.println();
        }

        announceWinner(cars);
    }

    // 우승자 판정 로직
    private static void announceWinner(Car[] cars) {
        // 최종 위치가 가장 큰 자동차들 찾기
        List<Integer> carPositions = new ArrayList<>();
        for (Car car : cars) {
            carPositions.add(car.getPosition());
        }
        int maxPosition = Collections.max(carPositions);

        // 우승자 목록 생성
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        String winnersName = String.join(", ", winners);

        // 최종 우승자 발표
        System.out.println("최종 우승자 : " + winnersName);
    }
}