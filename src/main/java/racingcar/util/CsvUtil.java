package racingcar.util;

import racingcar.validator.StringValidator;

import java.util.Arrays;
import java.util.List;

/**
 * CSV 문자열과 리스트 간 변환 기능을 제공한다.
 */
public class CsvUtil {
    /**
     * CSV 형식의 문자열을 리스트로 변환한다.
     *
     * @param csv 분리할 CSV 형식의 문자열
     * @return 분리된 문자열 리스트
     */
    public static List<String> convertCsvToList(String csv) {
        StringValidator.requireNonBlank(csv);

        String[] csvArray = csv.trim().split(",");
        return Arrays.stream(csvArray).toList();
    }

    /**
     * 리스트를 CSV 형식의 문자열로 변환한다.
     *
     * @param list 변환할 문자열 리스트
     * @return 쉼표로 연결된 문자열, 비어 있을 경우 빈 문자열
     */
    public static String convertListToCsv(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        return String.join(", ", list);
    }
}
