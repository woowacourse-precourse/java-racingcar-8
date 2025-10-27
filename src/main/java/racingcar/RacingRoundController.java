package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RacingRoundController {

    private List<Car> cars;
    private int rounds;

    public void startGame() {
        try {
            initializeGame();
            playGame();
            showResult();
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    /*
    * 게임을 세팅시작하는 함수,
    * 각 자동차이름, 게임횟수를 정한다.
    */
    private void initializeGame() {
        this.cars = setTheCarFromUser();
        this.rounds = setRoundsFromUser();
    }

    //자동차 이름을 유저에게 입력받는 함수
    private List<Car> setTheCarFromUser() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String nameInput =Console.readLine();
        List<String> carNames = Collections.singletonList(nameInput);//검증을 여기서 진행해야겠네

        return carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    //게임을 세팅하는 함수
    private int setRoundsFromUser() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return readRoundCount(); //검증은 나중에
    }

    public static int readRoundCount() {
        return Integer.parseInt(Console.readLine());
    }

    /*
    * 게임을 진행하는 함수
    */
    private void playGame() {
        for (int i=0; i< rounds; i++){
            calculateRound();
            printRoundResult(cars); //application에 구현된 함수, 추후 옳겨야겠네
        }
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + car.getPositions());
        }
        System.out.println();
    }

    //현재 라운드를 진행하는 함수
    private void calculateRound() {
        for (Car car : cars) {
            car.HowMuchDoTheCarHave2Leave();
        }
    }

    /*
    * 게임의 결과를 출력하는 함수
    */
    private void showResult() {
        List<String> winner = findWinner();
        printWinners(winner);
    }

    //최종 우승자를 출력
    public static void printWinners(List<String> winnerName) {
        String winner = String.join(", ", winnerName);
        System.out.println("최종 우승자 : " + winner);
    }

    //우승자를 찾는 함수, findMaxPosition()으로 가장 많이 간 자동차를 찾는다.
    private List<String> findWinner() {
        int maxPosition = findMaxPosition();
        return cars.stream()
                .filter(car -> car.isAtPosition(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    //가장 큰 position을 찾는 함수
    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            maxPosition = compareAfterGetMaxNumber(maxPosition, car.getPositions());
        }
        return maxPosition;
    }

    //현재 MaxPosition과 newPosition중 어떤게 더 큰지 비교 후 가장 큰걸 리턴하는 함수
    private int compareAfterGetMaxNumber(int currentMax, int newPosition) {
        if (newPosition > currentMax) {
            return newPosition;
        }
        return currentMax;
    }
}
