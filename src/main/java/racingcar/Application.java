package racingcar;

import java.util.ArrayList;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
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
        //경주 횟수 받기
        int racingCnt=Integer.parseInt(readLine());
        //경주 진행
        for (int i=0;i<racingCnt;i++){
            //자동차별 경주 진행
            for(RacingCar car:cars){
                car.setDice();
                car.move();
            }
            //회차별 결과 출력 함수
        }
        //우승자 출력 함수
    }
}
