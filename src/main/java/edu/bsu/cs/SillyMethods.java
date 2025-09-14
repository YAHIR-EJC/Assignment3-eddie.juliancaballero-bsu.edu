package edu.bsu.cs;

public class SillyMethods {
    public boolean didGuess42 (int number){
        return number == 42;
    }

    public String countTo (int count){
        StringBuilder result = new StringBuilder("0");
        for (int i = 0; i < count; i++){
            result.append(" ").append(i + 1);
        }
        return result.toString();
    }
}