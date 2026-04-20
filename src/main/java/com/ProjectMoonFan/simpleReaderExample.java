package com.ProjectMoonFan;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class simpleReaderExample {
    public static void main(String[] args) throws FileNotFoundException
    {
        FileReader fileReader = new FileReader("poemsOfAMachine.txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        while(bufferedReader.readLine())
        {}

    }
}
