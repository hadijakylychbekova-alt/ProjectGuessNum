package org.example;

import java.util.Scanner;

public class InputUtils {
    private static final Scanner scanner = new Scanner(System.in);
    public static int readInt(){
        while(true){
            String input = scanner.nextLine().trim();
            try{
                return Integer.parseInt(input);
            }catch(NumberFormatException e){
                System.out.println("Wrong choice, try again:");
            }
        }
    }
    static String readLine(){
        return scanner.nextLine().trim();
    }
}



