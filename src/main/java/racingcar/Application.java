package racingcar;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {
        String[] carNames = getCarName();
        int moveCount = getMoveCount();
        Car[] cars = new Car[carNames.length];
        for(int i=0;i<carNames.length;i++){
            cars[i] = new Car(carNames[i]);
        }
        System.out.println();
        System.out.println("실행 결과");

        repeatMove(cars, moveCount);
        printWinner(cars);
    }

    public static void printWinner(Car[] cars){
        int maxMove = -1;
        List<Integer> winners = new ArrayList<Integer>();
        System.out.print("최종 우승자 : ");
        for(int i = 0;i<cars.length;i++){
            if(maxMove < cars[i].curLoc){
                maxMove = cars[i].curLoc;
                winners.clear();
                winners.add(i);
            }
            else if(maxMove == cars[i].curLoc){
                winners.add(i);
            }
        }
        for(int i = 0;i<winners.size();i++){
            if(i != 0){
                System.out.print(", ");
            }
            
            System.out.print(cars[winners.get(i)].name);
        }
        System.out.println();
    }

    public static void repeatMove(Car[] cars, int N){
        for(int i = 0;i<N;i++){
            moveTotalCars(cars);
        }
    }
    public static String[] getCarName(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        if(line == null || line.isBlank()){
            throw new IllegalArgumentException();
        }
        String[] cars = line.trim().split(",");
        for(int i = 0;i<cars.length;i++){
            cars[i] = cars[i].trim();
            if(cars[i].length()<1||cars[i].length()>5){
                throw new IllegalArgumentException();
            }
        }
        return cars;
    }
    public static int getMoveCount(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        if(line == null || line.isBlank()){
            throw new IllegalArgumentException();
        }
        try{
        int result = Integer.parseInt(line.trim());
        return result;
        }
        catch(Exception e){
            throw new IllegalArgumentException();
        }
    }
    public static void moveTotalCars(Car[] cars){
        for (Car car : cars) {
            car.move();
            car.print();
        }
        System.out.println();
    }
}

class Car{
    String name;
    int curLoc = 0;
    Car(String name){
        this.name = name;
    }

    void print(){
        System.out.print(this.name+" : ");
        System.out.println("-".repeat(this.curLoc));
    }

    void move(){
        int val = Randoms.pickNumberInRange(0, 9);
        if(val >= 4){
            this.curLoc++;
        }
    }
}