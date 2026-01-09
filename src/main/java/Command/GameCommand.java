package main.java.Command;

public interface GameCommand {

    void execute();

    void undo();

    String getDescription();

    boolean wasSuccessful();

}
