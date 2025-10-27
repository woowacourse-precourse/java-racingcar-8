package racingcar.model;

import java.util.ArrayList;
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
	
	public List<Car> selectWinner() {
		int maxGo = 0;
		List<Car> winnerCars = new ArrayList<>();
		
		for(Car car : cars) {
			if(car.getGo() > maxGo) {
				maxGo = car.getGo();
			}
		}
		
		for(Car car : cars) {
			if(car.getGo() == maxGo) {
				winnerCars.add(car);
			}
		}
		
		return winnerCars;
	}
	
	

}
