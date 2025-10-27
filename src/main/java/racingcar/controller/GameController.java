package racingcar.controller;

import java.util.List;
import racingcar.io.InputManager;
import racingcar.io.OutputManager;
import racingcar.model.Car;
import racingcar.model.CarEntries;
import racingcar.model.vo.Attempt;
import racingcar.util.Random;
import racingcar.util.ReadUtil;

public class GameController {
    private InputManager inputManager ;
    private OutputManager outputManager;
    private CarEntries carEntries;
    private Attempt attempt;

    public GameController(InputManager inputManager, OutputManager outputManager, CarEntries carEntries) {
        this.inputManager = inputManager;
        this.outputManager = outputManager;
        this.carEntries = carEntries;
    }

    public void run(){
        saveInform();

        outputManager.writeConsole("실행 결과");
        calculateMoving();

        result();
    }

    private void saveInform(){
        outputManager.writeConsole("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputs = inputManager.readConsole();
        String[] carsName = ReadUtil.splitNames(inputs);
        saveCars(carsName);

        outputManager.writeConsole("시도할 횟수는 몇 회인가요?");
        inputs = inputManager.readConsole();
        int number = ReadUtil.changeNumber(inputs);
        attempt = new Attempt(number);
        outputManager.writeConsole("");
    }

    private void calculateMoving(){
        for(int i = 0; i < attempt.attemptNumber(); i++){
            for(Car car : carEntries.getCars()){
                if(Random.getRandomNumber() >= 4){
                    car.addMoving();
                }
                System.out.print(car.getCarName() + " : " );
                for(int z = 0; z < car.getMoving(); z++){
                    System.out.println("-");
                }
            }
        }
    }

    private void result(){
        System.out.print("최종 우승자 : ");
        List<Car> cars = carEntries.getMaxMovingCars();
        for(int i = 0; i < carEntries.getMaxMovingCars().size(); i++){
            System.out.print(cars.get(i).getCarName());
        }
    }


    private void saveCars(String[] carsName){
        for(String carName : carsName){
            carEntries.addCar(new Car(carName));
        }
    }


}
