package racingcar.valid;

public final class InputValidatorFacade {

    private final Validator blankValidator;
    private final Validator moveCountValidator;
    private final Validator carNameDuplicateValidator;
    private final Validator carNameFormatValidator;

    public InputValidatorFacade(
            Validator blankValidator, Validator moveCountValidator,
            Validator carNameDuplicateValidator, Validator carNameFormatValidator)
    {
        this.blankValidator = blankValidator;
        this.moveCountValidator = moveCountValidator;
        this.carNameDuplicateValidator = carNameDuplicateValidator;
        this.carNameFormatValidator = carNameFormatValidator;
    }

    public void carNameValid(String readCarName){
        blankValidator.valid(readCarName);
        carNameDuplicateValidator.valid(readCarName);
        carNameFormatValidator.valid(readCarName);
    }

    public void moveCountValid(String readMoveCount){
        blankValidator.valid(readMoveCount);
        moveCountValidator.valid(readMoveCount);
    }
}
