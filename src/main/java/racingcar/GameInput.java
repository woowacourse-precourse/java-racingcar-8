package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Game 클래스에 필요한 정보를 유저의 입력에서 받는 역할을 합니다.
 */
public class GameInput {

    private static final int MAX_CARS_NUMBER = 10;
    private static final int MAX_ATTEMPTS = 30;
    private static final int MIN_ATTEMPTS = 1;
    private static final String INPUT_REGEX = "(^[a-zA-Z0-9]{1,5})(,[a-zA-Z0-9]{1,5})*$";

    /**
     * 입력한 문자열이 올바른지 확인합니다.
     *
     * @param in 입력한 문자열
     * @return true if 입력한 문자열이 주어진 조건에 맞게 입력되었을 경우, else false.
     */
    private static boolean isValid(String in) {
        if (in.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return Pattern.matches(INPUT_REGEX, in);
    }

    /**
     * 주어진 문자열에서 ,를 기준으로 이름을 추출해 새로 Car object를 생성하고, 생성한 Car Objects를 ArrayList에 저장합니다. 만역 이름을 10개 초과 입력하거나 중복된 이름이 있을
     * 경우, IllegalArgumentException을 던집니다. 이 메소드는 getCarName()의 내부에서만 쓰입니다.
     *
     * @param in 입력한 문자열
     * @return 추출한 이름을 기반으로 만든 ArrayList of Car objects
     */
    private static ArrayList<Car> nameParser(String in) {
        List<String> input = Arrays.asList(in.split(","));
        HashSet<String> names = new HashSet<>((input));
        if (input.size() > MAX_CARS_NUMBER || names.size() != input.size()) {
            throw new IllegalArgumentException(); // 이름을 초과 입력 또는 중복된 이름이 있을 경우 예외 처리
        }
        ArrayList<Car> cars = new ArrayList<>();

        for (String n : input) { // 순서 유지하기 위해서 리스트를 기준으로 만듦
            cars.add(new Car(n));
        }

        return cars;
    }

    /**
     * 유저 입력을 받아 ,를 기준으로 이름을 추출해 새로 Car object를 생성하고, 생성한 Car Objects를 ArrayList에 저장합니다. 만약 입력한 문자열의 syntax가 잘못 되었다면
     * IllegalArgumentException을 던집니다.
     *
     * @return 입력한 문자열에서 추출한 이름을 기반으로 만든 ArrayList of Car objects
     */
    public static ArrayList<Car> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String in = Console.readLine();
        in = in.replaceAll("\\s", "");  // 공백 있을시 삭제해줌
        if (!isValid(in)) {
            throw new IllegalArgumentException();
        }
        return nameParser(in);
    }

    /**
     * 입력한 문자열을 받아 시도할 횟수를 정수로 반환합니다 만역 입력된 문자열이 음수이거나, 30을 넘거나, 또는 정수로 변환될 수 없는 경우, IllegalArgumentException을 던집니다.
     *
     * @return 시도할 횟수를 정수로 반환
     */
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

    // for Test

    /**
     * getCarName()과 똑같이 동작하지만 Car object 대신 주어진 차 이름을 String ArrayList에 저장합니다. 이 메소드는 Junit 테스트케이스에서만 쓰여야 합니다.
     *
     * @return 자동차 이름의 String ArrayList
     */
    public static ArrayList<String> getCarNamesTest() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String in = Console.readLine();
        in = in.replaceAll("\\s", "");  // 공백 있을시 삭제해줌
        if (!isValid(in)) {
            throw new IllegalArgumentException();
        }
        return nameParserTest(in);
    }

    /**
     * nameParser()과 똑같이 동작하지만 Car object 대신 주어진 차 이름을 String ArrayList에 저장합니다. 이 메소드는 getCarNameTest()안에서만 쓰여야 합니다.
     *
     * @return 자동차 이름의 String ArrayList
     */
    private static ArrayList<String> nameParserTest(String in) {
        List<String> input = Arrays.asList(in.split(","));
        HashSet<String> names = new HashSet<>((input));
        if (input.size() > MAX_CARS_NUMBER || names.size() != input.size()) {
            throw new IllegalArgumentException(); // 이름을 초과 입력 또는 중복된 이름이 있을 경우 예외 처리
        }
        ArrayList<String> cars = new ArrayList<>();

        for (String n : input) { // 순서 유지하기 위해서 리스트를 기준으로 만듦
            cars.add(n); // test 용도이기때문에 그대로 작성
        }

        return cars;
    }


}
