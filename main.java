import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        int[][] grades = new int[5][3]; 
        String[] subjects = {"Math", "Science", "English"};

       
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = input.next();

            for (int j = 0; j < 3; j++) {
                System.out.print("Enter grade in " + subjects[j] + ": ");
                int grade = input.nextInt();

                
                while (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade.");
                    System.out.print("Enter grade in " + subjects[j] + ": ");
                    grade = input.nextInt();
                }

                grades[i][j] = grade;
            }
        }

        String choice = "";

        while (!choice.equals("0")) {
            System.out.println();
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = input.next();

            if (choice.equals("1")) {
               
                for (int i = 0; i < 5; i++) {
                    System.out.println(names[i]);
                }

            } else if (choice.equals("2")) {
                
                for (int i = 0; i < 5; i++) {
                    System.out.println(names[i] + ":");
                    for (int j = 0; j < 3; j++) {
                        int g = grades[i][j];
                        String letter;
                        if (g >= 85) {
                            letter = "A";
                        } else if (g >= 75) {
                            letter = "B";
                        } else if (g >= 65) {
                            letter = "C";
                        } else if (g >= 50) {
                            letter = "D";
                        } else {
                            letter = "F";
                        }
                        System.out.println("  " + subjects[j] + ": " + g + " (" + letter + ")");
                    }
                }

                
                System.out.println();
                for (int j = 0; j < 3; j++) {
                    int sum = 0;
                    int highest = grades[0][j];
                    for (int i = 0; i < 5; i++) {
                        sum = sum + grades[i][j];
                        if (grades[i][j] > highest) {
                            highest = grades[i][j];
                        }
                    }
                    double average = sum / 5.0;
                    System.out.println(subjects[j] + " -> Average: " + average
                            + ", Highest: " + highest);
                }

            } else if (choice.equals("3")) {
              
                System.out.print("Enter name to search: ");
                String search = input.next();
                boolean found = false;

                for (int i = 0; i < 5; i++) {
                    if (names[i].equalsIgnoreCase(search)) {
                        found = true;
                        System.out.println(names[i] + ":");
                        for (int j = 0; j < 3; j++) {
                            int g = grades[i][j];
                            String letter;
                            if (g >= 85) {
                                letter = "A";
                            } else if (g >= 75) {
                                letter = "B";
                            } else if (g >= 65) {
                                letter = "C";
                            } else if (g >= 50) {
                                letter = "D";
                            } else {
                                letter = "F";
                            }
                            System.out.println("  " + subjects[j] + ": " + g + " (" + letter + ")");
                        }
                    }
                }

                if (!found) {
                    System.out.println("Student not found.");
                }

            } else if (choice.equals("4")) {
               
                int passed = 0;
                for (int i = 0; i < 5; i++) {
                    int sum = grades[i][0] + grades[i][1] + grades[i][2];
                    double average = sum / 3.0;
                    if (average >= 50) {
                        passed++;
                    }
                }
                System.out.println("Passed students: " + passed);

            } else if (choice.equals("0")) {
                System.out.println("Goodbye!");

            } else {
                System.out.println("Invalid option.");
            }
        }
    }
}