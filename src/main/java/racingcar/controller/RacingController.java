package racingcar.controller;

import racingcar.model.Racer;
import racingcar.model.RandomGenerator;
import racingcar.view.Input;
import racingcar.view.Output;

import java.util.ArrayList;
import java.util.List;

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
        output.init();
        String[] name = input.UserName();

        //output.askFrequnency();
        //input.Number(); int
        output.askFrequnency();
        int frequnency = input.Number();

        //output.runResult();
        output.runResult();

        //유저 이름을 토대로 객체 생성 후 배열로 생성
        Racer[] racers = makeArray(name);

        //반복 횟수만큼 for문
            //유저 수 만큼 Random.retunArray(num)
            //랜덤이 4이상일시 Racer.move()를 이용하여 앞으로 이동
            //situation(String[] )
        situation(racers, frequnency);

        //가장 많이 움직인 우승자 선별 문자열로
        String[] result = findWinner(racers);

        //output.printWinner(String[])
        output.printWinner(result);
    }

    private Racer[] makeArray(String[] inputs)
    {
        Racer[] result = new Racer[inputs.length];
        for (int i = 0; i < inputs.length; i++)
        {
            result[i] = new Racer(inputs[i]);
        }
        return result;
    }

    private void situation(Racer[] object, int num)
    {

        for (int i = 0; i < num; i++)
        {
            int[] randomInt = randomGenerator.returnArray(object.length);
            moveRacer(object, randomInt);
            output.situation(object);
            System.out.println();
        }
    }

    private void moveRacer(Racer[] object, int[] num)
    {
        for (int i = 0; i < object.length; i++)
        {
            if(num[i]>=4)
            {
                object[i].move();
            }
        }

    }

    private int findMaxPosition(Racer[] racers)
    {
        int maxPosition = 0;
        for(Racer racer :racers)
        {
            if(racer.getStatus() > maxPosition)
            {
                maxPosition = racer.getStatus();
            }
        }
        return maxPosition;
    }

    private String[] findWinner(Racer[] racers)
    {
        List<String> winners = new ArrayList<>();

        int maxPosition = findMaxPosition(racers);

        for (Racer racer : racers)
        {
            if (racer.getStatus() == maxPosition)
            {
                winners.add(racer.getName());
            }
        }

        return winners.toArray(new String[0]);
    }
}
