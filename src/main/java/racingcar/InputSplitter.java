package racingcar;

import java.util.ArrayList;
import java.util.List;

public class InputSplitter {


  public List<String> readCarNames(String input){

    //1. 이름 입력받은걸 , 기준으로 파싱한다.
    List<String> nameList = new ArrayList<>();
    String[] nameCollection = input.split(",");

    //2. 각 이름들에서 공백을 제거한다. -> 중간 공백은 따로 말이 없었으니 포함한다.
    for (String name : nameCollection) {
      String trimName = name.trim();
      nameList.add(trimName);
    }
    return nameList;
  }
}
