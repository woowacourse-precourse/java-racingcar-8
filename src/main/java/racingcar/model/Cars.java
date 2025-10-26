package racingcar.model;

import java.util.*;
import racingcar.policy.MovePolicy;
import racingcar.policy.NumberGenerator;

public class Cars {
    private final List<Car> values;

    private Cars(List<Car> cars){this.values = List.copyOf(cars);}
    //담기
    public static Cars of(List<String> names){
        List<Car> cars = new ArrayList<>();
        for(String n : names) {
            cars.add(new Car(n));
        }
        return new Cars(cars);
    }
    //전진
    public void moveAll(NumberGenerator gen, MovePolicy policy){
        for(Car c: values){
            c.moveIf(gen.next(),policy);
        }
    }
    //비교
    public int maxPosition() {
        if(values.isEmpty()) return 0;
        return Collections.max(values, Comparator.comparingInt(Car::position)).position();

    }
    //우승자 찾기
    public List<String> winnerNames(){
        int max = maxPosition();
        List<String> winners = new ArrayList<>();
        for(Car c : values){
            if(c.position() == max) winners.add(c.name());
        }
        return winners;
    }
    public List<Car> values() {return values;}

}
