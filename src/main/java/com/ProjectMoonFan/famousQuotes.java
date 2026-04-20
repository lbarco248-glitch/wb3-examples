package com.ProjectMoonFan;

import java.util.Scanner;

public class famousQuotes {
    static Scanner input = new Scanner(System.in);
    public static void main (String[] args) {
    String[] quotes =
            {"Raging Sword Hand!",
            "I challenge my fate!",
            "This is the end!",
            "For those we must protect!",
            "Onwards!",
            "Bingo!",
            "This is gonna hurt!",
            "I hope this works...",
            "Die!",
            "Perish!"};
    System.out.println("Please select a number between 1 and 10 to receive a random quote.");

    try
    {
    int number = input.nextInt() - 1;
    System.out.print(quotes[number]);}

    catch(Exception e)
    {
        System.out.println("Invalid input. Please select a number between 1 - 10 to receive a random quote.");
    }
}
//Rn I am working on the try and catch addition. This is how it runs.
}
