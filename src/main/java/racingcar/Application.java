package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Racing Car Game의 실행 진입점 클래스.
 * 사용자 입력을 받고, 게임 진행 및 결과 출력을 담당한다.
 */
public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        ResultView resultView = new ResultView();

        // 사용자로부터 자동차 이름 목록과 시도 횟수를 입력받음
        List<String> carNames = inputView.getCarNames();
        int attempts = inputView.getAttempts();

        // 경주 게임 초기화
        RacingGame racingGame = new RacingGame(carNames);
        resultView.printResultTitle();

        // 각 시도마다 모든 자동차 이동 후 결과 출력
        for (int i = 0; i < attempts; i++) {
            racingGame.moveAllCars();
            resultView.printRoundResult(racingGame.getCars());
        }

        // 최종 우승자 계산 및 출력
        List<String> winners = racingGame.getWinners();
        resultView.printWinners(winners);
    }
}

/**
 * 자동차 객체를 표현하는 클래스.
 * 각 자동차는 이름(name)과 현재 위치(position)를 가진다.
 */
class Car {

    private final String name; // 자동차 이름
    private int position = 0;  // 이동 횟수(위치)
    private static final int MOVE_THRESHOLD = 4; // 이동 기준 랜덤 값

    /**
     * 자동차 생성자. 이름 유효성 검증 포함.
     */
    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    /**
     * 자동차 이름 검증 메서드.
     * 이름은 1자 이상, 5자 이하, 공백 불가.
     */
    private void validateName(String name) {
        if (name == null || name.isBlank() || name.length() > 5) {
            throw new IllegalArgumentException(
                    "자동차 이름은 1자 이상, 5자 이하의 공백이 아닌 문자열이어야 합니다."
            );
        }
    }

    /**
     * 난수(Random)에 따라 자동차를 전진시킨다.
     * 난수가 4 이상이면 position +1.
     */
    public void move(Random random) {
        int randomNumber = random.nextInt(10);
        if (randomNumber >= MOVE_THRESHOLD) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}

/**
 * 실제 게임 로직을 담당하는 클래스.
 * 자동차 리스트를 관리하고 이동 및 우승자 계산을 수행한다.
 */
class RacingGame {

    private final List<Car> cars;  // 경주에 참여하는 자동차 목록
    private final Random random = new Random();

    /**
     * 자동차 이름 목록으로 게임 초기화.
     * 각 이름으로 Car 객체를 생성한다.
     */
    public RacingGame(List<String> carNames) {
        this.cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    /**
     * 모든 자동차를 1회 이동시킨다.
     */
    public void moveAllCars() {
        cars.forEach(car -> car.move(random));
    }

    /**
     * 현재 자동차 리스트 반환.
     */
    public List<Car> getCars() {
        return cars;
    }

    /**
     * 가장 멀리 간 자동차(우승자) 목록 반환.
     */
    public List<String> getWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}

/**
 * 사용자 입력을 담당하는 클래스.
 * 자동차 이름과 시도 횟수를 입력받는다.
 */
class InputView {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * 자동차 이름 입력 메서드.
     * 쉼표(,) 기준으로 이름을 구분하여 List로 반환.
     */
    public List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        return List.of(input.split(","))
                .stream()
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * 시도 횟수 입력 메서드.
     * 숫자가 아닐 경우 예외 발생.
     */
    public int getAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = scanner.nextLine().trim();

        try {
            int attempts = Integer.parseInt(input);
            if (attempts <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return attempts;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효한 숫자를 입력해야 합니다.");
        }
    }
}

/**
 * 게임 실행 결과를 출력하는 클래스.
 * 각 라운드별 결과와 최종 우승자를 출력한다.
 */
class ResultView {

    /**
     * 결과 출력 시작 메시지.
     */
    public void printResultTitle() {
        System.out.println("\n실행 결과");
    }

    /**
     * 각 라운드별 자동차 이동 결과 출력.
     */
    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    /**
     * 최종 우승자 출력.
     */
    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}