package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private InputView() {}

    public static String[] readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어 있습니다.");
        }
        String[] tokens = line.split(",");
        String[] names = new String[tokens.length];
        int i = 0;
        for (String token : tokens) {
            String name = token.trim();
            validateName(name);
            names[i] = name;
            i++;
        }
        return names;
    }

    public static int readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        if (line == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어 있습니다.");
        }
        int value;
        try {
            value = Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return value;
    }

    private static void validateName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + name);
        }
    }
}
