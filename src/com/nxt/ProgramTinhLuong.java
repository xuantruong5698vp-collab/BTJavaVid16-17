package com.nxt;

import java.util.Scanner;

public class ProgramTinhLuong {
    public static void main(String[] args) {
        System.out.println("Chương trình tính thuế thu nhập");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập họ tên nhân viên:");
        String fullName = scanner.nextLine();
        System.out.println("Nhập lương nhân viên:");
        double salary = scanner.nextDouble();

        double tax = 0;
        double salaryRemain = 0;

        if (salary < 7000000) {
            tax = salary * 10 / 100;
        } else if (salary >=7000000 && salary <= 15000000){
            tax = salary * 20 / 100;
        } else {
            tax = salary * 30 / 100;
        }

        System.out.println("Thuế: " + tax);
        salaryRemain = salary - tax;
        System.out.println("Thực lĩnh: " + salaryRemain);
    }
}
