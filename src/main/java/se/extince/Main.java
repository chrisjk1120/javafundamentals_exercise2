package se.extince;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
     void main() {

        if(checkLeapYear(this.nextYear())) {
            System.out.println("Is leap year");
        } else {
            System.out.println("This is not a leapyear");
    }

    }
    private int nextYear(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a year: ");
        return scanner.nextInt();
    }
    private static boolean checkLeapYear(int year) {
        if ((year % 4 == 0)  && (year % 100 != 0) |(year % 400 == 0)) {
            return true;
        } else {
            return false;
        }

    }

}



