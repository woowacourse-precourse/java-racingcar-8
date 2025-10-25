package racingcar.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import racingcar.domain.*;

public class RacingGame {
    // Constants

    // Fields
    private final Track track;
    private final int attempts;
    private final List<CarState> states;

    // Public constructor
    public RacingGame(List<Car> providedParticipants, Track providedTrack, int providedAttempts) {
        validateAttemptsIsPositive(providedAttempts);
        this.track = Objects.requireNonNull(providedTrack, "Track은 null일 수 없습니다.");
        this.states = wrapAsStates(providedParticipants);
        this.attempts = providedAttempts;
    }

    // Public methods
    public void ready() {
        // TODO 이름 중복 체크, 시도 횟수 유효성 검증 (1 이상), lap, distance 초기화
    }

    public void play() {
        // TODO 레이싱 게임 업데이터
    }

    public void finish() {
        // TODO 우승자 계산
    }

    public int getLapOf(String carName) {
        // TODO 해당 이름의 차의 lap 리턴
        return 0;
    }

    public int getDistanceOf(String carName) {
        // TODO 해당 이름의 차의 distance 리턴
        return 0;
    }

    public List<String> getWinners() {
        // TODO 현재 lap 최댓값을 가진 name들을 입력 순으로 추출
        return null;
    }

    // Private methods
    private List<CarState> wrapAsStates(List<Car> participants) {
        validateNoDuplicateNames(participants);
        List<CarState> list = new ArrayList<>();
        for (Car car : participants) {
            list.add(new CarState(car, 0, 0));
        }
        return list;
    }

    private void validateNoDuplicateNames(List<Car> participants) {
        // TODO 현재 자동차 이름 중복 검증
    }

    private void validateAttemptsIsPositive(int providedAttempts) {
        // TODO 시도 횟수 1 이상 검증
    }

    // Inner types
    private static class CarState {
        // Constants

        // Fields
        private final Car car;
        private int lap;
        private int distance;

        // Public constructor
        private CarState(Car providedCar, int providedCarLap, int providedCarDistance) {
            this.car = providedCar;
            this.lap = providedCarLap;
            this.distance = providedCarDistance;
        }
    }
}