package racingcar.view;

import java.util.ArrayList;
import java.util.List;

public class InputSplitter {


  public List<String> readCarNames(String input) {

    List<String> nameList = new ArrayList<>();
    String[] nameCollection = input.split(",");

    for (String name : nameCollection) {
      String trimName = name.trim();
      nameList.add(trimName);
    }
    return nameList;
  }
}
