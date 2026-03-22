package org.example.exercise04;

public class InputValidator {
    public static String sanitizeInput(String input){
        if(input == null){
            return "";
        }

        input = input.trim();

        input = input.replace("--","");
        input = input.replace(";","");
        input = input.replace("'","");

        return input;
    }
}
