package Homework;

import java.util.Scanner;

public class Lec4_bai10_TriangleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap canh thu nhat: ");
        int a = sc.nextInt();
        System.out.println("nhap canh thu hai: ");
        int b = sc.nextInt();
        System.out.println("nhap canh thu ba: ");
        int c = sc.nextInt();
        
        if(a+b<c || b+c<a || a+c<b){
            System.out.println("cac canh nay khong the tao thanh tam giac");
        }else if(a == b && b == c && c == a){
            System.out.println("cac canh hop le, day la tam giac deu");
        }else if(a == b || b == c || c == a){
            System.out.println("cac canh hop le, day la tam giac can");
        }else{
            System.out.println("cac canh hop le, day la tam giac khong can");
        }
    }
}
