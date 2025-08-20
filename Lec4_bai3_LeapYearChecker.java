package Homework;

import java.util.Scanner;

public class Lec4_bai3_LeapYearChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("nhap nam: ");
        int year = sc.nextInt();
        
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " la nam nhuan");
        }else{
            System.out.println(year + " khong phai la nam nhuan");
        }
    }
}
