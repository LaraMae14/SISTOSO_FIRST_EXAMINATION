package sistoso_exam1;

import java.util.Scanner;

public class SISTOSO_EXAM1 {

   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students to enroll: ");
        int count = input.nextInt();
        input.nextLine();

        String[] names = new String[count];
        String[] address = new String[count];
        int[] gradeLevel = new int[count];
        String[] gender = new String[count];
        double[] gwa = new double[count];
        String[] remark = new String[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Full Name: ");
            names[i] = input.nextLine();

            System.out.print("Address: ");
            address[i] = input.nextLine();

            System.out.print("Grade Level: ");
            gradeLevel[i] = input.nextInt();
            input.nextLine();

            System.out.print("Gender: ");
            gender[i] = input.nextLine();

            System.out.print("GWA: ");
            gwa[i] = input.nextDouble();
            input.nextLine();

            if (gwa[i] >= 75) {
                remark[i] = "PASSED";
            } else {
                remark[i] = "FAILED";
            }
        }

        System.out.println("\n===============================");
        System.out.println("   ENROLLED STUDENTS REPORT");
        System.out.println("===============================");

        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Full Name: " + names[i]);
            System.out.println("Address: " + address[i]);
            System.out.println("Grade Level: " + gradeLevel[i]);
            System.out.println("Gender: " + gender[i]);
            System.out.println("GWA: " + gwa[i] + "%");
            System.out.println("Remarks: " + remark[i]);
        }

        input.close();
    }
}

    
    
    
    





    