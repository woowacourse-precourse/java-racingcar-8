package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.Car;
import racingcar.view.RacingcarInput;
import racingcar.view.RacingcarOutput;

import java.util.ArrayList;
import java.util.List;

// 입력부터 결과 출력까지 레이스 흐름을 다루는 클래스
public class RacingController {

    // 입력을 받고 라운드를 돌린 뒤 우승자를 출력한다.
    public void run() {

        // 1) 사용자 입력
        List<String> carNames = RacingcarInput.inputRacingcarName();
        int round = RacingcarInput.inputRacingRound();

        // 2) 자동차 객체 생성
        List<Car> carList = new ArrayList<>();
        for (String carName : carNames) {
            Car car = new Car(carName);
            carList.add(car);
        }

        System.out.println();

        // 3) 라운드 진행 및 중간 결과 출력
        System.out.println("실행 결과");
        for (int i = 0; i < round; i++) {
            runRound(carList);
            RacingcarOutput.printCarsPosition(carList);
        }

        // 4) 우승자 계산 및 최종 결과 출력
        List<Car> winnerList = findWinners(carList);
        RacingcarOutput.printWinners(winnerList);
    }

    // 한 번의 라운드에서 전진 여부를 판별한다.
    private void runRound(List<Car> cars) {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            if (randomNumber >= 4) {
                car.move();
            }
            // 👇 디버깅용 출력
//            System.out.println(
//                    car.getName() + "의 랜덤값: " + randomNumber + " → 위치: " + car.getPosition()
//            );
        }
    }

    // 가장 멀리 이동한 자동차들을 반환한다.
    private List<Car> findWinners(List<Car> cars) {
        List<Car> winnerList = new ArrayList<>();
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
                winnerList = new ArrayList<>();
                winnerList.add(car);
            } else if (car.getPosition() == maxPosition) {
                winnerList.add(car);
            }

        }
        return winnerList;
    }
}
