package racingcar.domain;

import racingcar.strategy.MoveStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RacingGameService {
    private final List<Car> cars;
    private final MoveStrategy moveStrategy;

    public RacingGameService(List<Car> cars, MoveStrategy moveStrategy) {
        this.cars = cars;
        this.moveStrategy = moveStrategy;
    }

    // 한 라운드를 실행
    public void playRound(){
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

    public List<Car> getCars(){
        // 일반 게터면 객체의 수정이 가능하지만 해당 코드로 읽기 전용으로 반환
        return Collections.unmodifiableList(cars);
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

}
