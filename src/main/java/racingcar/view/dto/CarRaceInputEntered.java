package racingcar.view.dto;

/**
 * '자동차 경주' 게임의 입력 값에 대한 DTO를 정의하는 레코드이다.
 * @param namesOfCarRaceEntered 입력 받은 경주할 자동차 이름들 (쉼표로 구분됨)
 * @param numberOfAttemptsEntered 입력 받은 시도할 횟수
 */
public record CarRaceInputEntered(String namesOfCarRaceEntered, int numberOfAttemptsEntered) { }