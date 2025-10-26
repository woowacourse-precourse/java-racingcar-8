package racingcar.domain;

import racingcar.exception.Validator;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;

public class Game {
    private List<Car> cars;
    private List<String> winners;

    private Game(List<String> carNameList){
        Validator.validateCarNameList(carNameList);
        this.cars=new ArrayList<>();
        this.winners=new ArrayList<>();
    }

    public static Game buildGame(List<String> carNameList){
        Game game=new Game(carNameList);
        game.enrollCar(carNameList);
        return game;
    }
    // 경주에 참여할 자동차 등록
    private void enrollCar(List<String> carNameList){
        for (String carName : carNameList){
            cars.add(Car.buildCar(carName));
        }
    }

    // 게임 진행
    public void playRound(List<Integer> randomNumbers){
        for (int i = 0; i < cars.size(); i++){
            Car car = cars.get(i);
            car.updatePosition(randomNumbers.get(i));
        }
    }

    // 우승자 계산
    public void calculateWinners(){
        Integer winnerPosition = getWinnerPosition();
        for (Car car : cars){
            addWinner(car, winnerPosition);
        }
    }

    // 우승자 위치 반환
    private Integer getWinnerPosition(){
        Integer winnerPosition = 0;
        for (Car car : cars){
            Integer position = car.getCarPosition();
            winnerPosition = Math.max(winnerPosition, position);
        }
        return winnerPosition;
    }

    // 우승자 추가
    private void addWinner(Car car, Integer winnerPosition){
        if (car.getCarPosition() == winnerPosition){
            winners.add(car.getCarName());
        }
    }

    // 우승자 반환
    public List<String> getWinners(){
        calculateWinners();
        return winners;
    }

    // 게임 결과 반환
    public Map<String,Integer> getGameResult(){
        Map<String,Integer> gameResult = new LinkedHashMap<>();
        for (Car car : cars){
            gameResult.put(car.getCarName(), car.getCarPosition());
        }
        return gameResult;
    }
}
