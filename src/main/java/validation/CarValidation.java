package validation;

import constant.NumberConstant;

public class CarValidation {
    public boolean isValidName(String name) {
        if (!(name.isBlank()) && name.length() <= NumberConstant.NAME_MAXIMUM_LENGTH) {
            return true;
        }
        throw new IllegalArgumentException("Invalid name!, name is " + name);
    }
}
