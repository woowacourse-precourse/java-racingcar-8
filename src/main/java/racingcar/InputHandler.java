package racingcar;

public class InputHandler {

    private static final int MAX_NAME_LENGTH = 5;

    public static String[] getCarNames(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }

        String[] names = input.split(",");

        for (String name : names) {
            if (name.trim().isEmpty() || name.trim().length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
            }
        }
        return names;
    }

    public static int getTryCount(String input) {
        try {
            int count = Integer.parseInt(input.trim());
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력해야 합니다.");
        }
    }

}
