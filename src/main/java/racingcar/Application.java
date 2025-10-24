package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;


public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        String carInput = readLine();
        String[] carsName = carInput.split(",");
        int carsLength = carsName.length;

        Car[] cars = new Car[carsLength];
        for(int i=0;i< carsLength;i++){
            cars[i] = new Car(carsName[i]);
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        String attemptsInput = readLine();
        int attempts = Integer.parseInt(attemptsInput);

        for(int i=0;i<attempts;i++){
            //각 차마다 전진/멈춤 계산
            for(Car car : cars){
                int randomNumber =pickNumberInRange(0,9);
                if(randomNumber>=4){
                    car.forward();
                }
            }
            //실행 결과 출력
            System.out.println("실행 결과");
            for (Car car : cars) {
                car.printCarLocation();
            }
        }

        int max=0;

        for (Car car : cars) {
            max = Math.max(car.getLocation(),max);
        }

        StringBuilder winners = new StringBuilder();
        for (Car car : cars) {
            if(car.getLocation()==max){
                winners.append(car.getName());
                winners.append(", ");
            }
        }

        winners.delete(winners.length()-2,winners.length());

        System.out.println(winners);
    }
}
