package racingcar.validator;

import java.util.List;

/**
 * 여러 타입에 공통으로 적용되는 검증을 담당한다.
 */
public class CommonValidator {
    /**
     * 객체가 {@code null}이 아닌지 확인한다.
     *
     * @param object       검사할 객체
     * @param errorMessage 검증 실패 시 사용할 메시지
     */
    public static <T> void requireNonNull(T object, String errorMessage) {
        if (object == null) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    /**
     * 리스트가 비어 있지 않은지 확인한다.
     *
     * @param list         검사할 리스트
     * @param errorMessage 검증 실패 시 사용할 메시지
     */
    public static <T> void requireNonEmptyList(List<T> list, String errorMessage) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
