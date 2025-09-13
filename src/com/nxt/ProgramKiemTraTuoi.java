package com.nxt;

import java.util.Scanner;

public class ProgramKiemTraTuoi {
    public static void main(String[] args) {
        System.out.println("Chương trnh kểm tra độ tuổi");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập tuổi của học sinh:");

        int age = scanner.nextInt();

        if (age >= 16){
            System.out.println("Đủ điều kiện vào lớp 10");
        } else {
            System.out.println("Chưa đủ điều kiện");
        }
    }
}
