package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.print("경주 할 자동차 이름을 입력해주세요:");
        String[] carNames = validCarNames();

        System.out.println("시도할 횟수는 몇 회인가요?");
        int tryCount = validTryCounts();

        System.out.println("실행 결과");

        String result = RacingCar.racing(carNames,tryCount);
        System.out.println("최종 우승 차량 :" + result);
    }

    private static String[] validCarNames() { // 차량 네임 5글자 이하, 빈 문자 안됌
        String CarName = Console.readLine();
        if (CarName == null) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요");
        }
        String[] raw = CarName.split(",");
        for (String s : raw) {
            String name = s.trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백 불가");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5글자 이하까지 가능합니다.");
            }
        }
        return raw;
    }

    private static int validTryCounts() { // 시도 횟수는 1이상, 음수 안됌, 숫자만 가능
        String input = Console.readLine().trim();
        try {
            int tryCount = Integer.parseInt(input);

            if (tryCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1이상 이여야합니다.");
            }
            return tryCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도는 숫자로만 가능합니다.");
        }
    }
}
