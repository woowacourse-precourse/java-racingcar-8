package racingcar.controller;

import racingcar.domain.car.Car;
import racingcar.domain.car.CarFactory;
import racingcar.domain.round.Round;
import racingcar.view.ApplicationView;

import java.util.List;

public class GameManager {

    private final ApplicationView view;
    private final CarFactory carFactory;

    public GameManager(ApplicationView view, CarFactory carFactory) {
        this.view = view;
        this.carFactory = carFactory;
    }

    public void start() {
        List<Car> carGroup = joinCarGroup();
        Round round = Round.from(carGroup);
        int count = requestTryCount();

        showProcessMessage();
        startGame(count, round);
        announceWinner(round);
    }

    private List<Car> joinCarGroup() {
        String input = view.requestCarName();
        return enterCarGroup(input);
    }

    private List<Car> enterCarGroup(String input) {
        return carFactory.createCarGroup(input);
    }

    private int requestTryCount() {
        return view.requestTryCount();
    }

    private void showProcessMessage() {
        view.showProcessMessage();
    }

    private void startGame(int count, Round round) {
        for (int i = 0; i < count; i++) {
            round.start();
            showRoundResult(round);
        }
    }

    private void showRoundResult(Round round) {
        view.showRoundResult(round.toResult());
    }

    private void announceWinner(Round round) {
        view.showWinners(round.announceWinner());
    }

}
