package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.RacingCar;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RacingCarController {

    public static List<RacingCar> cars = new ArrayList<>();

    public void powerOn(){
        // 입력 및 검증
        String carName = InputView.getCarName();
        String[] names = checkNameValid(carName);

        String tryNum = InputView.getTryNumber();
        checkTryNumValid(tryNum);

        // 자동차 게임 실행
        OutputView.printInstruction();
        for(int i=0; i<names.length;i++){
            cars.add(new RacingCar(names[i]));
        }
        for(int i=0; i<Integer.parseInt(tryNum); i++) {
            goGame();
        }

        // 최종 우승자 출력
        int max = cars.stream().mapToInt(RacingCar::getWinNumber).max().getAsInt();
        List<String> winnerList = cars.stream()
                .filter(car -> car.getWinNumber() == max)
                .map(RacingCar::getName)
                .toList();
        OutputView.printWinner(winnerList);
    }

    public int runCar(){
        int cnt = 0;
        while(true){
            int n = Randoms.pickNumberInRange(0,9);
            if(n < 4) break;
            cnt++;
        }
        return cnt;
    }

    public void goGame(){
        int[] distances = new int[cars.size()];

        for(int i=0; i<cars.size(); i++){
            distances[i] = runCar();
            OutputView.printRunResult(cars.get(i).getName(), distances[i]);
        }

        int maxDistance = Arrays.stream(distances).max().getAsInt();
        for(int i=0; i<distances.length; i++){
            if(distances[i] == maxDistance){
                cars.get(i).addWinNumber();
            }
        }
        OutputView.newLine();
    }

    public String[] checkNameValid(String carName){
        if(carName.isEmpty()){
            throw new IllegalArgumentException("입력값이 존재하지 않습니다");
        }
        String[] names = carName.split(",");
        for(int i=0; i<names.length; i++){
            names[i] = names[i].trim();
            if(names[i].length() > 5){
                throw new IllegalArgumentException("이름이 5자 이하가 아닙니다");
            }
        }
        return names;
    }

    public void checkTryNumValid(String tryNum){
        if(tryNum.isEmpty()){
            throw new IllegalArgumentException("입력값이 없습니다");
        }

        try{
            Integer.parseInt(tryNum);
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("정수가 아닙니다");
        }
    }
}

