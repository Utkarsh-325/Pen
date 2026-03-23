package src.strategy;

public class ThickWritingStrategy implements strategy.WritingStrategy {

    public void write(String text) {
        System.out.println(text + " is being written with thick strokes");
    }
}