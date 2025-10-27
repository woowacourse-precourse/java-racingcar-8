package racingcar.controller;

import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;
import java.util.ArrayList;
import java.util.List;

/**
 * RacingController
 * - 초보자 스타일로 단계별로 나눠서 구현 중
 * - 이번 단계: 입력받은 자동차 이름을 쉼표로 나누고, 빈 이름이 있을 경우 예외 발생
 */
public class RacingController {

    private final ConsoleInput input;
    private final ConsoleOutput output;

    public RacingController(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        // 사용자의 입력을 받아서 자동차 이름을 리스트로 변환해보기
        output.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = input.readLine();

        // 이름을 쉼표로 나누고 다듬기
        List<String> carNames = splitByCommaAndTrim(rawNames);

        // 단순하게 확인용 출력
        output.println("입력된 자동차 이름 개수: " + carNames.size());
        for (int i = 0; i < carNames.size(); i++) {
            output.println(" - 이름[" + i + "] = '" + carNames.get(i) + "'");
        }
    }

    /**
     * 입력받은 문자열을 쉼표로 나누고, 양쪽 공백을 제거하여 리스트로 반환한다.
     * 단, 이름이 비어있으면 IllegalArgumentException 발생.
     */
    private List<String> splitByCommaAndTrim(String raw) {
        List<String> result = new ArrayList<>();

        if (raw == null) {
            return result; // null이면 그냥 빈 리스트 반환
        }

        String[] parts = raw.split(",");
        for (int i = 0; i < parts.length; i++) {
            String name = parts[i];
            if (name == null) {
                name = "";
            }

            String trimmed = name.trim();

            // 🚨 이름이 비어있으면 예외 발생
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }

            result.add(trimmed);
        }

        return result;
    }
}
