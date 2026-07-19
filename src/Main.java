//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    {

                Scanner input = new Scanner(System.in);

                String[] names = new String[5];
                int[] sub1 = new int[5];
                int[] sub2 = new int[5];
                int[] sub3 = new int[5];

                for (int i = 0; i < 5; i++) {

                    System.out.print("Enter Student Name: ");
                    names[i] = input.next();

                    do {
                        System.out.print("Enter Subject 1 Grade: ");
                        sub1[i] = input.nextInt();
                    } while (sub1[i] < 0 || sub1[i] > 100);

                    do {
                        System.out.print("Enter Subject 2 Grade: ");
                        sub2[i] = input.nextInt();
                    } while (sub2[i] < 0 || sub2[i] > 100);

                    do {
                        System.out.print("Enter Subject 3 Grade: ");
                        sub3[i] = input.nextInt();
                    } while (sub3[i] < 0 || sub3[i] > 100);
                }

                int choice;

                do {

                    System.out.println("===== MENU =====");
                    System.out.println("1. Show All Students");
                    System.out.println("2. Show All Students Grades");
                    System.out.println("3. Search Student");
                    System.out.println("4. Count Passed Students");
                    System.out.println("0. Exit");

                    System.out.print("Enter Choice: ");
                    choice = input.nextInt();

                    switch (choice) {

                        case 1:

                            for (int i = 0; i < 5; i++) {
                                System.out.println(names[i]);
                            }

                            break;

                        case 2:

                            for (int i = 0; i < 5; i++) {

                                System.out.println("Name : " + names[i]);
                                System.out.println("Subject 1 : " + sub1[i]);
                                System.out.println("Subject 2 : " + sub2[i]);
                                System.out.println("Subject 3 : " + sub3[i]);
                            }
                            break;

                        case 3:

                            System.out.print("Enter Student Name: ");
                            String search = input.next();

                            boolean found = false;

                            for (int i = 0; i < 5; i++) {

                                if (names[i].equalsIgnoreCase(search)) {

                                    found = true;

                                    System.out.println("Name : " + names[i]);
                                    System.out.println("Subject 1 : " + sub1[i]);
                                    System.out.println("Subject 2 : " + sub2[i]);
                                    System.out.println("Subject 3 : " + sub3[i]);
                                }
                            }

                            if (!found) {
                                System.out.println("Student Not Found.");
                            }

                            break;

                        case 4:

                            int count = 0;

                            for (int i = 0; i < 5; i++) {

                                if (sub1[i] >= 50 && sub2[i] >= 50 && sub3[i] >= 50) {
                                    count++;
                                }

                            }

                            System.out.println("Passed Students = " + count);

                            break;

                        case 0:
                            System.out.println("Good Bye");
                            break;

                        default:
                            System.out.println("Invalid Choice");

                    }

                } while (choice != 0);

            }
        }


