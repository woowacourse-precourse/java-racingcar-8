package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private static final int MIN_ROUNDS = 1;
    private static final String COMMA = ",";
    private static final String POSITION_MARK = "-";
    
    private final List<Car> cars;
    
    public RacingGame(String carNamesInput) {
        this.cars = createCars(carNamesInput);
    }
    
    private List<Car> createCars(String carNamesInput) {
        List<Car> carsList = new ArrayList<>();
        String[] names = carNamesInput.split(COMMA);
        
        for (String name : names) {
            addCarIfValid(carsList, name);
        }
        
        validateAtLeastOneCar(carsList);
        
        return carsList;
    }
    
    private void addCarIfValid(List<Car> carsList, String name) {
        String trimmedName = name.trim();
        if (!trimmedName.isEmpty()) {
            carsList.add(new Car(trimmedName));
        }
    }
    
    private void validateAtLeastOneCar(List<Car> carsList) {
        if (carsList.isEmpty()) {
            throw new IllegalArgumentException("최소 한 대의 자동차가 필요합니다.");
        }
    }
    
    public void play(int rounds) {
        validateRounds(rounds);
        printStartMessage();
        
        for (int i = 0; i < rounds; i++) {
            playOneRound();
            printRoundResult();
        }
    }
    
    private void validateRounds(int rounds) {
        if (rounds < MIN_ROUNDS) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
    
    private void printStartMessage() {
        System.out.println("\n실행 결과");
    }
    
    private void playOneRound() {
        for (Car car : cars) {
            int randomValue = Randoms.pickNumberInRange(0, 9);
            car.move(randomValue);
        }
    }
    
    private void printRoundResult() {
        for (Car car : cars) {
            printCarPosition(car);
        }
        System.out.println();
    }
    
    private void printCarPosition(Car car) {
        System.out.print(car.getName() + " : ");
        for (int i = 0; i < car.getPosition(); i++) {
            System.out.print(POSITION_MARK);
        }
        System.out.println();
    }
    
    public void announceWinner() {
        List<String> winners = determineWinners();
        printWinner(winners);
    }
    
    private List<String> determineWinners() {
        int maxPosition = getMaxPosition();
        List<String> winners = new ArrayList<>();
        
        for (Car car : cars) {
            addWinnerIfEqual(car, maxPosition, winners);
        }
        
        return winners;
    }
    
    private void addWinnerIfEqual(Car car, int maxPosition, List<String> winners) {
        if (car.getPosition() == maxPosition) {
            winners.add(car.getName());
        }
    }
    
    private int getMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            maxPosition = updateMaxPosition(car, maxPosition);
        }
        return maxPosition;
    }
    
    private int updateMaxPosition(Car car, int maxPosition) {
        if (car.getPosition() > maxPosition) {
            return car.getPosition();
        }
        return maxPosition;
    }
    
    private void printWinner(List<String> winners) {
        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winners));
    }
}

