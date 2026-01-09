package main.java.Validation;

import main.java.Core.Character;

public abstract class ValidationHandler {
    protected ValidationHandler nextHandler;
    protected String handlerName;

    public ValidationHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    public ValidationHandler setNext(ValidationHandler handler) {
        this.nextHandler = handler;
        return handler;
    }

    public ValidationResult validate(Character character) {
        ValidationResult result = new ValidationResult();

        doValidate(character, result);

        if (!result.isValid() && shouldStopOnError()) {
            result.addInfo("Validation arrêtée à: " + handlerName);
            return result;
        }

        if (nextHandler != null) {
            ValidationResult nextResult = nextHandler.validate(character);
            result.merge(nextResult);
        }

        return result;
    }

    protected abstract void doValidate(Character character, ValidationResult result);

    protected boolean shouldStopOnError() {
        return false;
    }

    public String getHandlerName() {
        return handlerName;
    }
}