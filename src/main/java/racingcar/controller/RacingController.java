package racingcar.controller;

import racingcar.model.Racer;
import racingcar.model.RandomGenerator;
import racingcar.view.Input;
import racingcar.view.Output;

public class RacingController
{
    private final Input input;
    private final Output output;
    private final RandomGenerator randomGenerator;

    public RacingController()
    {
        this.input = new Input();
        this.output = new Output();
        this.randomGenerator = new RandomGenerator();
    }

    public void run()
    {
        //output.init();
        //input.UserName(); String[]
        //output.askFrequnency();
        //input.Number(); int
        //output.runResult();

        //유저 이름을 토대로 객체 생성 후 배열로 생성
        //반복 횟수만큼 for문
            //유저 수 만큼 Random.retunArray(num)
            //랜덤이 4이상일시 Racer.move()를 이용하여 앞으로 이동
            //situation(String[] )

        //가장 많이 움직인 우승자 선별 문자열로

        //output.printWinner(String[])
    }
}
