package Homework;

import java.util.Scanner;

public class Lec4_bai8_Quadrant {
    public static int quadrant(double x, double y){
        if(x > 0 && y > 0){
            return 1;
        }else if(x < 0 && y > 0){
            return 2;
        }else if(x < 0 && y < 0){
            return 3;
        }else if(x > 0 && y < 0){
            return 4;
        }else{
            return 0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("nhap toa do x: ");
        int x = sc.nextInt();
        
        System.out.print("nhap toa do y: ");
        int y = sc.nextInt();
        
        int kq = quadrant(x, y);
        
        if(kq == 0){
            System.out.println("diem nam tren truc toa do");
        }else{
            System.out.println("dien thuoc goc phan tu thứ: " + kq);
        }
    }
}
