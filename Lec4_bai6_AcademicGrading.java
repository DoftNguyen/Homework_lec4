package Homework;

import java.util.Scanner;

public class Lec4_bai6_AcademicGrading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap diem trung binh cua ban: ");
        double avg = sc.nextDouble();
        
        if (avg >=9 && avg <= 10) {
            System.out.println("Xuat Sac");
        }else if(avg >=8 && avg <= 8.9){
            System.out.println("Tot");
        }else if(avg >= 6.5 && avg <= 7.9){
            System.out.println("Kha");
        }else if(avg >= 5 && avg <= 6.4){
            System.out.println("Trung binh");
        }else if(avg <= 5){
            System.out.println("Khong dat");
        }
    }
}
