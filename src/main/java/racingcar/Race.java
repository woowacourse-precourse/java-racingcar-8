package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private List<Car> racingCars = new ArrayList<>();

    private void setRacingCars(String[] names){
        for(String name : names){
            racingCars.add(new Car(name));
        }
    }

    //checks input list of car names
    private String[] checkCarNames(String names){
        String[] listName = names.split(",");

        for(String name : listName){
            if(name.isEmpty()){
                throw new IllegalArgumentException("Name must not be empty");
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
