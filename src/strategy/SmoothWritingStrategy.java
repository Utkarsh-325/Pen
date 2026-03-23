package src.strategy;

public class SmoothWritingStrategy implements strategy.WritingStrategy {

    public void write(String text) {
        System.out.println(text + " is being written smoothly");
    }
}