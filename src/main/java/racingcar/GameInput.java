package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class GameInput {

    private static final int MAX_CARS_NUMBER = 10;
    private static final int MAX_ATTEMPTS = 30;
    private static final int MIN_ATTEMPTS = 1;
    private static final String INPUT_REGEX = "(^[a-zA-Z0-9]{1,5})(,[a-zA-Z0-9]{1,5})*$";

    private static boolean isValidRegex(String in) {
        if (in.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return Pattern.matches(INPUT_REGEX, in);
    }

    private static ArrayList<Car> nameParser(String in) {
        List<String> input = Arrays.asList(in.split(","));
        HashSet<String> names = new HashSet<>((input));
        if (input.size() > MAX_CARS_NUMBER || names.size() != input.size()) {
            throw new IllegalArgumentException();// 이름을 초과 입력 또는 중복된 이름이 있을 경우 예외 처리
        }
        ArrayList<Car> cars = new ArrayList<>();

        for (String n : input) { // 순서 유지하기 위해서 리스트를 기준으로 만듦
            cars.add(new Car(n));
        }

        return cars;
    }

    public static ArrayList<Car> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String in = Console.readLine();
        in = in.replaceAll("\\s", "");  //공백 있을시 삭제해줌
        if (!isValidRegex(in)) {
            throw new IllegalArgumentException();
        }
        return nameParser(in);
    }

    public static int getAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String in = Console.readLine();
        in = in.replaceAll("\\s", "");
        int attempts;
        try {
            attempts = Integer.parseInt(in);
            if (attempts > MAX_ATTEMPTS || attempts < MIN_ATTEMPTS) { // 음수를 입력하거나 30을 넘으면 예외 발생
                throw new IllegalArgumentException();
            }
        } catch (final NumberFormatException e) {
            throw new IllegalArgumentException(); // 입력한 값이 integer이 아닐 경우
        }

        return attempts;
    }

    //for Test
    public static ArrayList<String> getCarNamesTest() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String in = Console.readLine();
        in = in.replaceAll("\\s", "");  //공백 있을시 삭제해줌
        if (!isValidRegex(in)) {
            throw new IllegalArgumentException();
        }
        return nameParserTest(in);
    }

    private static ArrayList<String> nameParserTest(String in) {
        List<String> input = Arrays.asList(in.split(","));
        HashSet<String> names = new HashSet<>((input));
        if (input.size() > MAX_CARS_NUMBER || names.size() != input.size()) {
            throw new IllegalArgumentException();// 이름을 초과 입력 또는 중복된 이름이 있을 경우 예외 처리
        }
        ArrayList<String> cars = new ArrayList<>();

        for (String n : input) { // 순서 유지하기 위해서 리스트를 기준으로 만듦
            cars.add(n); // test 용도이기때문에 그대로 작성
        }

        return cars;
    }


}
