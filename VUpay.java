
package com.mycompany.vucourses;

import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {

        // Declare variables
        String moduleCode;
        String moduleName = "";
        int tuition = 0;

        Scanner input = new Scanner(System.in);

        // Prompt user
        System.out.println("====== Welcome to VUPay ======");
        System.out.print("Enter Module Code (BSF, BIT, BCS, BCE): ");
        moduleCode = input.nextLine().toUpperCase();

        // Check module code
        switch (moduleCode) {

            case "BSF":
                moduleName = "BSc. Software Engineering";
                tuition = 900000;
                break;

            case "BIT":
                moduleName = "BSc. Information Technology";
                tuition = 750000;
                break;

            case "BCS":
                moduleName = "BSc. Computer Science";
                tuition = 800000;
                break;

            case "BCE":
                moduleName = "BSc. Computer Engineering";
                tuition = 950000;
                break;

            default:
                System.out.println("Wrong Module Code details");
                return;
        }

        // Display results
        System.out.println("\n===== Course Details =====");
        System.out.println("Course Name: " + moduleName);
        System.out.println("Module Code: " + moduleCode);
        System.out.println("Tuition Fee: UGX " + tuition);

        input.close();
    }
}