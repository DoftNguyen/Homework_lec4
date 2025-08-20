package Homework;

import java.util.Scanner;

public class Lec4_bai1_EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("nhap 1 so nguyen: ");
        int num = sc.nextInt();
        
        if (num % 2 == 0) {
            System.out.println(num + "la so chan");
        }else{
            System.out.println(num + "la so le");
        }
    }
}
