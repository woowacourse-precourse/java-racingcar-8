package racingcar.domain;

import racingcar.strategy.MoveStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars; // 일급 컬렉션

    private Cars(List<Car> cars) {
        // 방어적 복사
        this.cars = List.copyOf(cars);
    }

    // 정적 팩토리 메서드
    public static Cars createCars(List<Car> cars) {
        return new Cars(cars);
    }

    // 한 라운드를 실행
    public void playRound(MoveStrategy moveStrategy){
        for(Car car : cars){
            if(moveStrategy.canMove()){
                car.move();
            }
        }
    }

    // 가장 멀리 간 Car의 이름을 반환
    public List<String> getWinners(){
        int maxPosition = findMaxPosition();
        List<String> winners = new ArrayList<>();

        for(Car car : cars){
            if(car.getPosition() == maxPosition){
                winners.add(car.getName());
            }
        }

        return winners;
    }

    // 가장 멀리 간 위치를 찾는 함수
    private int findMaxPosition(){
        int maxPosition = 0;

        for(Car car : cars){
            if(car.getPosition() > maxPosition){
                maxPosition = car.getPosition();
            }
        }

        return maxPosition;
    }

    public List<Car> getCars(){
        // 일반 게터면 객체의 수정이 가능하지만 해당 코드로 읽기 전용으로 반환
        return Collections.unmodifiableList(cars);
    }
}
