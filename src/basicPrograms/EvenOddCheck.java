package basicPrograms;

import java.util.Scanner;

public class EvenOddCheck {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        // get input from command line
        System.out.println("enter a number even or odd");
        int number = scanner.nextInt();
        if(number%2==0)
        {
            System.out.println(number +" is even");
        }
        else
        {
            System.out.println(number +" is odd");
        }


    }
}
