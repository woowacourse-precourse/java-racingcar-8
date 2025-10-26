package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConsoleInput {


    public void readCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        validateCarNameFormat(read());
    }

    public void readCarNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        validateCarNumber(read());
    }

    private String read() {
        String input = Console.readLine();
        validateBlank(input);
        return input;
    }

    private void validateCarNumber(String str) {
        try {
            int n = Integer.parseInt(str);
            if (n <= 0) {
                throw new IllegalArgumentException("시도 횟수를 양수로 입력해주세요.");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("정수를 입력해주세요.");
        }
    }

    /*
    (검증 목록)
    - 자동차 이름이 5자 초과
    - 쉼표(,)가 아닌 다른 기호가 포함됨
    - 쉼표(,)가 2개 이상 연속됨
    - 공백이 포함됨
     */
    private void validateCarNameFormat(String str) {
        Pattern pattern = Pattern.compile("^[a-zA-Z]{1,5}(,[a-zA-Z]{1,5})*$");
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("입력 형식에 맞지 않습니다.");
        }

    }

    private void validateBlank(String str) {
        if (str == null || str.isBlank()) {
            throw new IllegalArgumentException("값을 입력해주세요.");
        }
    }

}