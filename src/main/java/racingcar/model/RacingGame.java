package racingcar.model;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {
	
	private List<Car> cars;
	public RacingGame(List<Car> cars) {
		this.cars = cars;
	}
	
	public void playRound() {
		for(Car car: cars) {
			if(Randoms.pickNumberInRange(0, 9) >= 4) {
				car.move();
			}
		}
	}
	
	

}
