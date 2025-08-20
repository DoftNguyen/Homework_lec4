package Homework;

import java.util.Scanner;

public class Lec4_bai4_SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("nhap so nguyen thu nhat: ");
        int num1 = sc.nextInt();
        System.out.print("nhap so nguyen thu hai: ");
        int num2 = sc.nextInt();
        System.out.print("nhap phep tinh |+|-|*|/|: ");
        String op = sc.next();
        
        switch(op){
            case "+": System.out.println(num1 + " + " + num2 + " = " + (num1 + num2)); break;
            case "-": System.out.println(num1 + " - " + num2 + " = " + (num1 - num2)); break;
            case "*": System.out.println(num1 + " * " + num2 + " = " + (num1 * num2)); break;
            
            case "/":
                if(num2 != 0){
                    System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                }else{
                    System.out.println("khong the chia cho 0!!!");
                }
                break;
            default : System.out.println("phep tinh khong hop le!!");
        }
    }
}
