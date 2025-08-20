package Homework;

import java.util.Scanner;

public class Lec4_bai9_AbsoluteValueNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap mot so nguyen: ");
        int num = sc.nextInt();
        
        System.out.println("gia tri tuyet doi la " + Math.abs(num));
    }
}
