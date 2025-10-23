package racingcar.ioprocessor.input;

import inputhandler.InputHandler;

public class RacingGameInputProcessor {

    private final static int MAX_NAME_LENGTH = 5;

    private final InputHandler inputHandler;

    public RacingGameInputProcessor(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    public String[] getNames(){
        try {
            String[] names = inputHandler.read("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)").split(",");
            for (String name : names) {
                if(name.length() > MAX_NAME_LENGTH){
                    throw new IllegalArgumentException("자동차 이름은 5글자 이하만 가능합니다.");
                }
            }
            return names;
        }catch (Exception e){
            throw new IllegalArgumentException("자동차의 이름을 쉼표 구분자와 함께 입력해주세요.");
        }
    }

    public int getRaceCnt(){
        try {
            return Integer.parseUnsignedInt(inputHandler.read("시도할 횟수는 몇 회인가요?"));
        }catch (Exception e){
            throw new IllegalArgumentException("양의 정수를 입력해주세요.");
        }
    }

}
