package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String[] carNames = getCarName();
        int moveCount = getMoveCount();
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
}
