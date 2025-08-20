package Homework;

import java.util.Scanner;

public class Lec4_bai2_AgeCategorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("nhap tuoi cua ban: ");
        int age = sc.nextInt();
        
        if (age >= 0 && age <= 12){
            System.out.println("Tre em");
        }else if(age >= 13 && age <= 19){
            System.out.println("Thieu nien");
        }else if(age >= 20 && age <= 59){
            System.out.println("Nguoi lon");
        }else if(age >= 60){
            System.out.println("Nguoi cao tuoi");
        }
    }
}
