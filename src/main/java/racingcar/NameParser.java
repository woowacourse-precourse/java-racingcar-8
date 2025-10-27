package racingcar;

import java.util.*;

public class NameParser {

    public List<String> parseName(String text){

        List<String> names = new ArrayList<>();

        String[] splitNames = text.split(",");

        for(int i=0; i<splitNames.length; i++){
            String name = splitNames[i].trim();
        }

        return names;
    }
}
