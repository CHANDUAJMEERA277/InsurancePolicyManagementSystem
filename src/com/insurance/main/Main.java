package com.insurance.main;

import java.util.Scanner;

import com.insurance.service.PolicyService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PolicyService service =
                new PolicyService();

        int choice;

        do {

            System.out.println(
                    "\n===== INSURANCE POLICY MANAGEMENT =====");

            System.out.println("1. Add Policy");
            System.out.println("2. View Policies");
            System.out.println("3. Delete Policy");
            System.out.println("4. Renew Policy");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    service.addPolicy();
                    break;

                case 2:
                    service.viewPolicies();
                    break;

                case 3:
                    service.deletePolicy();
                    break;

                case 4:
                    service.renewPolicy();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 5);

        sc.close();
    }
}