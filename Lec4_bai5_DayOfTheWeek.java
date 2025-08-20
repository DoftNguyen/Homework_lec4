package Homework;

import java.util.Scanner;

public class Lec4_bai5_DayOfTheWeek {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap 1 so (1->7): ");
        int num = sc.nextInt();
        
        switch(num){
            case 1: System.out.println("Chu Nhat");break;
            case 2: System.out.println("Thu Hai");break;
            case 3: System.out.println("Thu Ba");break;
            case 4: System.out.println("Thu Tu");break;
            case 5: System.out.println("Thu Nam");break;
            case 6: System.out.println("Thu Sau");break;
            case 7: System.out.println("Thu Bay");break;
            default : System.out.println("ERROR!!!");
        }
    }
}
