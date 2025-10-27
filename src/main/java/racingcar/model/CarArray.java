package racingcar.model;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import camp.nextstep.edu.missionutils.Randoms;

public class CarArray {
    private List<Car> cars;

    // 생성자이자 cars 리스트에 자동차들을 넣는 함수
    public CarArray(String cars) {
        this.cars = Arrays.stream(cars.split(","))
                        .map(String::trim) // 이름 양쪽 공백 제거
                        .map(Car::new)     // Car 객체 생성
                        .collect(Collectors.toList());
    }

    // 랜덤값을 만들고 모든 자동차에 그 값을 넣는 함수
    public void moveAll() {
        for (int i = 0; i < cars.size(); i++) {
            int randomvalue = Randoms.pickNumberInRange(0, 9);
            cars.get(i).move(randomvalue);
        }
    }

    // 우승자의 위치를 파악하는 함수
    private int findWinnerPosition() {
        int max = 0;
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getPosition() > max){
                max = cars.get(i).getPosition();
            }
        }
        return max;
    }

    // 우승자의 위치를 이용해서 우승자의 이름을 파악하는 함수
    private List<String> findWinners() {
        int winnerposition = findWinnerPosition();
        return cars.stream()
                .filter(car -> car.getPosition() == winnerposition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    // 우승자들의 리스트를 문자열로 바꿔서 보내주는 함수
    public String getWinner() {
        return String.join(", ", findWinners());
    }

    public List<String> getInfo() {
        return cars.stream()
                .map(car -> car.getName() + " : " + "-".repeat(car.getPosition()))
                .collect(Collectors.toList());
    }
}
