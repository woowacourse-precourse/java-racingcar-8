package method;

import camp.nextstep.edu.missionutils.Randoms;
import domain.Car.Car;

import java.util.ArrayList;
import java.util.List;

public class RandomCarAdvance {
    
    private List<Car> carList = new ArrayList<>();
    private int advance;
    
    public void randomAdvance() {
        for (Car car : carList) {
            advance = Randoms.pickNumberInRange(0, 9);
            if (advance >= 4) car.addAdvanceCount();
        }
    }
    
    public RandomCarAdvance(List<Car> carList) {
        this.carList = carList;
    }
}
