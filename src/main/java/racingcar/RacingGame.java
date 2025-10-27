package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.*;
import java.util.function.Consumer;

// 전체 게임 로직 담당 클래스
final class RacingGame {
    private final List<Car> cars; // 경주할 자동차 리스트
    private final int rounds;    // 시도 횟수

    private RacingGame(List<Car> cars, int rounds) {
        this.cars = cars;
        this.rounds = rounds;
    }

    // 입력값으로부터 게임 객체 생성
    public static RacingGame of(String rawNames, int rounds) {
        List<String> names = parseNames(rawNames);
        Validator.validateNamesList(names);
        List<Car> cars = new ArrayList<>();
        for (String n : names) cars.add(Car.of(n));
        return new RacingGame(cars, rounds);
    }

    // 게임 실행 (매 라운드마다 결과 콜백)
    public void playEachRound(Consumer<Map<String, Integer>> afterRound) {
        for (int i = 0; i < rounds; i++) {
            for (Car c : cars) c.tryMove(Randoms.pickNumberInRange(0, 9)); // 랜덤 이동
            afterRound.accept(currentPositions()); // 각 라운드 결과 전달
        }
    }

    // 최종 우승자(동점 포함) 찾기
    public List<String> findWinners() {
        int max = cars.stream().mapToInt(Car::position).max().orElse(0);
        List<String> winners = new ArrayList<>();
        for (Car c : cars) if (c.position() == max) winners.add(c.name());
        return winners;
    }

    // 현재 자동차별 위치 맵 반환
    private Map<String, Integer> currentPositions() {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (Car c : cars) map.put(c.name(), c.position());
        return map;
    }

    // 이름 문자열을 리스트로 파싱
    private static List<String> parseNames(String raw) {
        String[] tokens = raw.split(",");
        List<String> names = new ArrayList<>();
        for (String t : tokens) names.add(t.trim());
        return names;
    }
}
