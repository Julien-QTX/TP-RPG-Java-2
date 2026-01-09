package main.java.Validation;

import main.java.Core.Character;

public class CharacterValidator {
    private ValidationHandler validationChain;

    public CharacterValidator() {
        buildDefaultChain();
    }

    private void buildDefaultChain() {
        NameValidator nameValidator = new NameValidator();
        HealthValidator healthValidator = new HealthValidator();
        StatsValidator statsValidator = new StatsValidator();
        TotalPointsValidator totalValidator = new TotalPointsValidator();
        BalanceValidator balanceValidator = new BalanceValidator();

        nameValidator
                .setNext(healthValidator)
                .setNext(statsValidator)
                .setNext(totalValidator)
                .setNext(balanceValidator);

        validationChain = nameValidator;
    }

    public void buildCustomChain(ValidationHandler firstHandler) {
        this.validationChain = firstHandler;
    }

    public ValidationResult validate(Character character) {
        if (character == null) {
            ValidationResult result = new ValidationResult();
            result.addError("Le personnage ne peut pas être null");
            return result;
        }

        return validationChain.validate(character);
    }

    public boolean validateAndDisplay(Character character) {
        ValidationResult result = validate(character);
        result.display();
        return result.isValid();
    }

    public boolean isValid(Character character) {
        return validate(character).isValid();
    }

    public void buildStrictChain() {
        NameValidator nameValidator = new NameValidator() {
            @Override
            protected boolean shouldStopOnError() {
                return true;
            }
        };

        HealthValidator healthValidator = new HealthValidator() {
            @Override
            protected boolean shouldStopOnError() {
                return true;
            }
        };

        StatsValidator statsValidator = new StatsValidator() {
            @Override
            protected boolean shouldStopOnError() {
                return true;
            }
        };

        nameValidator
                .setNext(healthValidator)
                .setNext(statsValidator);

        validationChain = nameValidator;
    }

    public void buildMinimalChain() {
        NameValidator nameValidator = new NameValidator();
        StatsValidator statsValidator = new StatsValidator();

        nameValidator.setNext(statsValidator);
        validationChain = nameValidator;
    }
}