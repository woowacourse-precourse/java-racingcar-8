package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Application{

    private static final int MOVE_CONDITION_THRESHOLD = 4;
    private static final int RANDOM_MIN_NUMBER = 0;
    private static final int RANDOM_MAX_NUMBER = 9;

    public static void main(String[] args){
        try{
            List<Car> cars = setupCars();
            int numberOfTries = setupTries();

            System.out.println("\n실행 결과");
            playGame(cars, numberOfTries);

            displayWinners(cars);

        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    private static List<Car> setupCars(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String[] names = input.split(",");
        
        List<Car> carList = new ArrayList<>();
        for (String name : names){
            String trimmedName = name.trim();
            validateCarName(trimmedName);
            carList.add(new Car(trimmedName));
        }

        if (carList.isEmpty()){
            throw new IllegalArgumentException("자동차 이름은 1개 이상 입력해야 합니다.");
        }
        return carList;
    }

    private static void validateCarName(String name){
        if (name.isEmpty()){
            throw new IllegalArgumentException("자동차 이름은 1자 이상이어야 합니다.");
        }
    }

    private static int setupTries(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        int tries;
        try{
            tries = Integer.parseInt(input);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (tries <= 0){
            throw new IllegalArgumentException("시도 횟수는 1 이상의 양수여야 합니다.");
        }
        return tries;
    }

    private static void playGame(List<Car> cars, int numberOfTries){
        for (int i = 0; i < numberOfTries; i++){
            playSingleRound(cars);
            printRoundResult(cars);
            System.out.println();
        }
    }

    private static void playSingleRound(List<Car> cars){
        for (Car car : cars){
            int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN_NUMBER, RANDOM_MAX_NUMBER);
            if (randomNumber >= MOVE_CONDITION_THRESHOLD){
                car.move();
            }
        }
    }

    private static void printRoundResult(List<Car> cars){
        for (Car car : cars){
            System.out.println(car.getStatusString());
        }
    }

    private static void displayWinners(List<Car> cars){
        int maxDistance = findMaxDistance(cars);
        
        String winners = cars.stream()
                .filter(car -> car.getPosition() == maxDistance)
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        
        System.out.println("최종 우승자 : " + winners);
    }

    private static int findMaxDistance(List<Car> cars){
        int maxDistance = 0;
        for (Car car : cars){
            maxDistance = Math.max(maxDistance, car.getPosition());
        }
        return maxDistance;
    }
}

class Car{
    private final String name;
    private int position;

    public Car(String name){
        this.name = name;
        this.position = 0;
    }

    public void move(){
        this.position++;
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }

    public String getStatusString(){
        return name + " : " + "-".repeat(position);
    }
}

