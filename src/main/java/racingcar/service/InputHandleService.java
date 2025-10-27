package racingcar.service;

import java.util.ArrayList;
import java.util.List;

import racingcar.model.Car;

public class InputHandleService {
	
	public static List<Car> parseCars(String stringNames){
		
		List<Car> cars = new ArrayList<>();
		String[] names = stringNames.split(",");
		
		for(int i=0; i<names.length; i++) {
			Car car = new Car(names[i]);
			cars.add(car);
		}
		
		return cars;
	}

}
