package main.java.Validation;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {
    private boolean valid;
    private List<String> errors;
    private List<String> warnings;
    private List<String> infos;

    public ValidationResult() {
        this.valid = true;
        this.errors = new ArrayList<>();
        this.warnings = new ArrayList<>();
        this.infos = new ArrayList<>();
    }

    public void addError(String message) {
        errors.add(message);
        valid = false;
    }

    public void addWarning(String message) {
        warnings.add(message);
    }

    public void addInfo(String message) {
        infos.add(message);
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public List<String> getErrors() {
        return errors;
    }

    public List<String> getWarnings() {
        return warnings;
    }

    public List<String> getInfos() {
        return infos;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public boolean hasWarnings() {
        return !warnings.isEmpty();
    }

    public boolean hasInfos() {
        return !infos.isEmpty();
    }

    public void display() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                  RÉSULTAT DE VALIDATION                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        if (valid) {
            System.out.println(" VALIDATION RÉUSSIE\n");
        } else {
            System.out.println(" VALIDATION ÉCHOUÉE\n");
        }

        if (hasErrors()) {
            System.out.println(" ERREURS (" + errors.size() + "):");
            for (String error : errors) {
                System.out.println("   ✗ " + error);
            }
            System.out.println();
        }

        if (hasWarnings()) {
            System.out.println(" AVERTISSEMENTS (" + warnings.size() + "):");
            for (String warning : warnings) {
                System.out.println("   ⚠ " + warning);
            }
            System.out.println();
        }

        if (hasInfos()) {
            System.out.println("️ INFORMATIONS (" + infos.size() + "):");
            for (String info : infos) {
                System.out.println("   ℹ " + info);
            }
            System.out.println();
        }

        System.out.println("═══════════════════════════════════════════════════════════════");
    }

    public String getSummary() {
        if (valid) {
            return "✓ Valide" + (hasWarnings() ? " (avec " + warnings.size() + " avertissement(s))" : "");
        } else {
            return "✗ Invalide (" + errors.size() + " erreur(s))";
        }
    }

    public void merge(ValidationResult other) {
        if (!other.isValid()) {
            this.valid = false;
        }
        this.errors.addAll(other.getErrors());
        this.warnings.addAll(other.getWarnings());
        this.infos.addAll(other.getInfos());
    }
}