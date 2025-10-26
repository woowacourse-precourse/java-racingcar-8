package racingcar;

import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RacingCarGame {
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;

    public void run(){
        // 2.1 경주할 자동차 이름 및 시도 횟수 입력
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputParser inputParser = new InputParser();
        String carInput = inputView.readCarNames();

        String[] carsName = inputParser.parseCarNames(carInput);

        Car[] cars = toCars(carsName);

        String attemptsInput = inputView.readAttempts();
        Attempts attempts = Attempts.of(attemptsInput);

        // 2.3 시도 횟수만큼 실행 구현
        for(int i=0;i<attempts.toInt();i++){
            // 2.2 각 자동차별로, 랜덤값을 얻어 낸 후에 자동차 전진 또는 멈춤 판단
            for(Car car : cars){
                int randomNumber =pickNumberInRange(RANDOM_MIN,RANDOM_MAX);
                if(randomNumber>=MOVE_THRESHOLD){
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

    private Car[] toCars(String[] carsName) {
        Car[] cars = new Car[carsName.length];
        for (int i = 0; i < carsName.length; i++) {
            cars[i] = new Car(carsName[i]);
        }
        return cars;
    }
}
