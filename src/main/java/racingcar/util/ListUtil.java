package racingcar.util;

import java.util.List;

/**
 * 리스트와 관련된 공통 유틸리티 기능을 제공한다.
 */
public class ListUtil {

    /**
     * 비어 있는 요소를 제거한 새로운 리스트를 반환한다.
     *
     * @param list 원본 리스트
     * @return 빈 문자열이 제거된 리스트
     */
    public static List<String> filterEmptyElements(List<String> list) {
        return list.stream()
                .filter((e) -> !e.isEmpty())
                .toList();
    }

    /**
     * 각 요소의 앞뒤 공백을 제거한다.
     *
     * @param list 원본 리스트
     * @return 공백이 제거된 리스트
     */
    public static List<String> trimElements(List<String> list) {
        return list.stream()
                .map(String::trim)
                .toList();
    }
}
