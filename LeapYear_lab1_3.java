package lab1;

import java.util.Scanner;

public class LeapYear_lab1_3 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter the year to find whether it is leap or not : ");
        int year=input.nextInt();
        if ((year % 4) == 0)
        {
            System.out.println("it is a leap year!!!");
        }
        else {
            System.out.println("It is not a leap year!!!");
        }
    }
}
