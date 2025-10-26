package racingcar.view;

import racingcar.model.Racer;

public class Output
{
    //경주차 이름 입력 요구
    public void init()
    {
        System.out.println(Message.INIT.getMessage());
    }

    //시도 횟수 입력 요구
    public void askFrequnency()
    {
        System.out.println(Message.FREQUNENCY.getMessage());
    }

    //실행결과
    public void runResult()
    {
        System.out.println(Message.RUNRESULT.getMessage());
    }

    //차수별 실행 결과 (객체 배열로 입력)
    public void situation(Racer[] racers)
    {
        for (Racer racer : racers)
        {
            System.out.println(
                racer.getName() +
                Message.COLON.getMessage() +
                Message.HYPHEN.getMessage().repeat(racer.getStatus())
            );
        }
    }


    //우승자 출력 (String 배열 입력)
    public void printWinner(String[] input)
    {
        System.out.println(
            Message.WINNER.getMessage() +
            Message.COLON.getMessage() +
            String.join(",", input)
        );
    }
}
