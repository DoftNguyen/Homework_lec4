package Homework;

import java.util.Scanner;

public class Lec4_bai7_FindTheMaximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap so nguyen thu nhat: ");
        int a = sc.nextInt();
        
        System.out.print("nhap so nguyen thu hai: ");
        int b = sc.nextInt();
        
        System.out.print("nhap so nguyen thu ba: ");
        int c = sc.nextInt();
        
        if(a > b && a > c){
            System.out.println("so lon nhat la: " + a);
        }else if(b > a && b > c){
            System.out.println("so lon nhat la: " + b);
        }else{
            System.out.println("so lon nhat la: " + c);
        }
    }
}
