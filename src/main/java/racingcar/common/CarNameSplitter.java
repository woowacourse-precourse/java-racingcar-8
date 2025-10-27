package racingcar.common;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarNameSplitter {
  public List<String> split(String input) {
    return Arrays.stream(input.split(","))
        .map(String::trim)
        .collect(Collectors.toList());
  }
}
