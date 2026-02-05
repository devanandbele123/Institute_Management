package com.cjc.ims.client;

import com.cjc.ims.service.KarveNagar;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KarveNagar kn = new KarveNagar();

        System.out.println("Enter 1 to continue \n Enter 2 to stop : ");
        int check = sc.nextInt();

        while (check <= 1){
            System.out.println("Enter 1 to Add Course"
                    + "\nEnter 2 to view Course"
                    + "\nEnter 3 to add Faculty"
                    + "\nEnter 4 to view Faculty"
                    + "\nEnter 5 to add Batch"
                    + "\nEnter 6 to view Batch"
                    + "\nEnter 7 to add Students"
                    + "\nEnter 8 to view Students"
                    + "\nEnter 0 to exit");
            int num = sc.nextInt();

            if (num == 1) {
                kn.addCourse();
            } else if (num == 2) {
                kn.viewCourse();
            } else if (num == 3) {
                kn.addFaculty();
            } else if (num == 4) {
                kn.viewFaculty();
            } else if (num == 5) {
                kn.addBatch();
            } else if (num == 6) {
                kn.viewBatch();
            } else if (num == 7) {
                kn.addStudent();
            } else if (num == 8) {
                kn.viewStudent();
            } else if (num == 0) {
                break;
            } else {
                System.out.println("Enter Correct Input");
            }
        }
    }
}
