package racingcar.util;

import racingcar.validator.StringValidator;

import java.util.Arrays;
import java.util.List;

public class CsvUtil {
    public static List<String> convertCsvToList(String csv) {
        StringValidator.requireNonBlank(csv);

        String[] csvArray = csv.trim().split(",");
        return Arrays.stream(csvArray).toList();
    }

    public static String convertListToCsv(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        return String.join(", ", list);
    }
}