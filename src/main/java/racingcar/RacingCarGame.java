package racingcar;

import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RacingCarGame {
    public void run(){
        // 2.1 경주할 자동차 이름 및 시도 횟수 입력
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputParser inputParser = new InputParser();
        String carInput = inputView.readCarNames();

        String[] carsName = inputParser.parseCarNames(carInput);
        int carsLength = carsName.length;

        Car[] cars = new Car[carsLength];
        for(int i=0;i< carsLength;i++){
            cars[i] = new Car(carsName[i]);
        }

        String attemptsInput = inputView.readAttempts();
        if (attemptsInput == null || attemptsInput.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해야 합니다");
        }
        final int attempts;
        try {
            attempts = Integer.parseInt(attemptsInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다");
        }

        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다");
        }

        // 2.3 시도 횟수만큼 실행 구현
        for(int i=0;i<attempts;i++){
            // 2.2 각 자동차별로, 랜덤값을 얻어 낸 후에 자동차 전진 또는 멈춤 판단
            for(Car car : cars){
                int randomNumber =pickNumberInRange(0,9);
                if(randomNumber>=4){
                    car.forward();
                }
            }
            //실행 결과 출력
            outputView.printRoundHeader();
            for (Car car : cars) {
                outputView.printCarStatus(car.getName(), car.getLocation());
            }
            System.out.println();
        }

        // 2.4 우승자 판단
        int max=0;
        for (Car car : cars) {
            max = Math.max(car.getLocation(),max);
        }

        ArrayList<String> winnerList = new ArrayList<>();
        for (Car car : cars) {
            if(car.getLocation()==max){
                winnerList.add(car.getName());
            }
        }

        String winners =  "최종 우승자 : " +String.join(",",winnerList);

        //2.5 우승자 출력
        outputView.printWinners(winners);
    }
}
