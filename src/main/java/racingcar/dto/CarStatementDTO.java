package racingcar.dto;

/**
 * 라운드 실행 결과를 View에 전달하기 위한 DTO입니다.
 *
 * @param name     자동차의 이름
 * @param distance 라운드 종료 후, 이동한 누적 거리
 */
public record CarStatementDTO(String name, int distance) {
}
