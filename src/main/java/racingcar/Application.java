package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line= Console.readLine().trim();
        String[] names = line.split(","); // 자동차 이름들

        if (line.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어있습니다.");
        }

        // 쉼표 기준으로 나누기
        String[] carNames = line.split(",");
        for (int i = 0; i < carNames.length; i++) {
            carNames[i] = carNames[i].trim();
            validateName(carNames[i]); // 이름별 유효성 검사
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        String strNum = Console.readLine().trim();
        int num = toInt(strNum); // 정수 에러체크 함수
        // 입력받은 차 개수만큼, 각 자동차의 이동 거리 저장할 배열 선언
        int[] positions = new int[carNames.length];

        System.out.println("\n실행결과");
        // 자동차 입력 횟수만큼 이동
        for (int i = 0; i < num; i++) {
            moveCars(carNames, positions);
            printRoundResult(carNames, positions); // 라운드별 결과도 출력
        }

        // 최종 위치 출력
        printWinners(carNames, positions);
    }

    // 차량들 이름 유효성 검증 함수
    private static void validateName(String name) {
        if (name.isEmpty())
            throw new IllegalArgumentException("자동차 이름 중 빈 이름이 있습니다.");
        if (name.length() > 5)
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 허용됩니다: " + name);
    }

    // 이동 횟수 입력값 유효성 검증 함수
    private static int toInt(String strNum) {
        int num;
        try {
            num = Integer.parseInt(strNum);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
        if (num <= 0)
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        return num;
    }

    // 전진, 멈춤 결정 함수
    private static void moveCars(String[] carNames, int[] positions) {
        for (int i = 0; i < carNames.length; i++) {
            int rand = Randoms.pickNumberInRange(0, 9);
            if (rand >= 4) positions[i]++; // 4 이상이면 전진
        }
    }

    // 점수 표시 "-" 여러 개 출력 함수
    private static String printScore(int count) {
        String result = "";
        for (int i = 0; i < count; i++) {
            result += "-";
        }
        return result;
    }

    // 결과보드판 출력 함수
    private static void printRoundResult(String[] carNames, int[] positions) {
        for (int i = 0; i < carNames.length; i++) {
            System.out.println(carNames[i] + " : " + printScore(positions[i]));
        }
        System.out.println();
    }

    // 최종 승자 찾기 함수
    private static void printWinners(String[] carNames, int[] positions) {
        int max = findMax(positions);                     // 최대값 찾기
        String winners = getWinnersString(carNames, positions, max); // 우승자 문자열 생성
        System.out.println("최종 우승자 : " + winners);  // 출력
    }

    // 최대값 계산 함수
    private static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }

    // 우승자 문자열 생성 함수 (쉼표 구분)
    private static String getWinnersString(String[] carNames, int[] positions, int max) {
        String result = "";
        for (int i = 0; i < carNames.length; i++) {
            if (positions[i] == max) {
                result += (result.isEmpty() ? "" : ", ") + carNames[i]; // depth 2
            }
        }
        return result;
    }

}
