

//Question 15: Write a java program to print all ASCII characters with their values.

import java.util.Scanner;

public class q15 {

    public static void main(String[] args) {

        char ch = 'A';
        while ( ch<='Z'){
        int result = (int)ch ;
        System.out.println( ch + " ="  +result);
       ch++;
}

    }
}