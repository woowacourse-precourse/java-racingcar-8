package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private List<Car> racingCars = new ArrayList<>();

    public void start(String names, String repeatCount){
        String[] carNames = checkCarNames(names);
        int raceCount = checkRaceRepeat(repeatCount);
        setRacingCars(carNames);

        while(raceCount > 0){
            race();
            raceCount--;
        }

        findWinner();
    }

    private void race(){
        for(Car car : racingCars){
            car.move();
            System.out.print(car.getName() + " : ");
            car.printDistance();
            System.out.println();
        }
    }

    private void findWinner(){
        int max = racingCars.getFirst().getDistance();
        List<String> winners = new ArrayList<String>();

        for(Car car : racingCars){
            if(max < car.getDistance()){
                max = car.getDistance();
            }
        }

        for(Car car : racingCars){
            if(max == car.getDistance()){
                winners.add(car.getName());
            }
        }

        String output = String.join(", ", winners);
        System.out.println("최종 우승자 : " + output);
    }

    private void setRacingCars(String[] names){
        for(String name : names){
            racingCars.add(new Car(name));
        }
    }

    //checks input list of car names
    private String[] checkCarNames(String names){
        String[] listName = names.split(",");

        if(listName.length == 0){
            throw new IllegalArgumentException("Name is not in valid form.");
        }

        for(String name : listName){
            if(name.isEmpty()){
                throw new IllegalArgumentException("Name must not be empty");
            }

            if(!name.matches("[a-zA-Z0-9]+")){
                throw new IllegalArgumentException("Name must be alphabet or numbers");
            }

            if(name.length() >= 5){
                throw new IllegalArgumentException("Name must be less than equal to 5");
            }
        }

        return listName;
    }

    //checks repeatCount is valid
    private int checkRaceRepeat(String repeatCount){
        if(repeatCount == null){
            throw new IllegalArgumentException("Race must be repeated at least once");
        }

        int raceRepeat;

        try{
            raceRepeat = Integer.parseInt(repeatCount);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException(e.getMessage());
        }

        return raceRepeat;
    }
}
