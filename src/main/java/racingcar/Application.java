package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        //입력 받기
        String[] carNames=readLine().split(",");
        //car 만들기
        ArrayList<RacingCar> cars= new ArrayList<>();
        for(String carName:carNames){
            if(carName.length()==0 || carName.length()>5){
                throw new IllegalArgumentException("Invalid car name");
            }
            cars.add(new RacingCar(carName));
        }
        System.out.println("시도할 횟수는 몇 회인가요?");
        //경주 횟수 받기
        int racingCnt=Integer.parseInt(readLine());
        if (racingCnt<=0){
            throw new IllegalArgumentException("Invalid racing cnt");
        }
        //경주 진행
        System.out.println("실행 결과");
        for (int i=0;i<racingCnt;i++){
            //자동차별 경주 진행
            for(RacingCar car:cars){
                car.setDice();
                car.move();
            }
            printRacingResult(cars);
        }
        printWinner(cars);
    }
    //회차별 결과 출력 함수
    private static void printRacingResult(ArrayList<RacingCar> cars){
        for (RacingCar car:cars){
            System.out.println(car.getName()+" : "+"-".repeat(car.getCnt()));
        }
    }
    //우승자 출력 함수
    private static void printWinner(ArrayList<RacingCar> cars){
        int macCnt=cars.stream()
                .mapToInt(RacingCar::getCnt)
                .max()
                .orElse(0);
        List<RacingCar> winners=cars.stream()
                .filter(car->car.getCnt()==macCnt)
                .toList();
        String winnerNames=winners.stream()
                        .map(RacingCar::getName)
                        .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : "+ winnerNames);
    }

}
