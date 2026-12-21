import java.util.Scanner;

public class Main {


    public static void displayAll(Student[] student) {

        System.out.println("Number of students: "
                + Student.getStudentCount());

        for (int i = 0; i < student.length; i++) {
            student[i].displayInfo();
        }
    }

        public static void searchStudent(Student[] student, Scanner s) {

            System.out.print("Enter ID to search: ");
            int id = s.nextInt();

            for (int i = 0; i < student.length; i++) {

                if (student[i].getId() == id) {
                    student[i].displayInfo();
                    return;
                }
            }

            System.out.println("Student not found.");
        }

    public static void updateGrades(Student[] student, Scanner s) {

        System.out.print("Enter student ID: ");
        int id = s.nextInt();

        for (int i = 0; i < student.length; i++) {

            if (student[i].getId() == id) {

                double mathgrade;
                double sciencegrade;

                do {
                    System.out.print("Enter new Math grade: ");
                    mathgrade = s.nextDouble();

                    if (mathgrade < 0 || mathgrade > 100)
                        System.out.println("Invalid grade! Try again.");

                } while (mathgrade < 0 || mathgrade > 100);

                do {
                    System.out.print("Enter new Science grade: ");
                    sciencegrade = s.nextDouble();

                    if (sciencegrade < 0 || sciencegrade > 100)
                        System.out.println("Invalid grade! Try again.");

                } while (sciencegrade < 0 || sciencegrade > 100);

                student[i].setMathGrade(mathgrade);
                student[i].setScienceGrade(sciencegrade);

                System.out.println("Grades updated successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }


    public static void highestAverage(Student[] student) {

        Student highest = student[0];

        for (int i = 1; i < student.length; i++) {

            if (student[i].getAverage() > highest.getAverage()) {
                highest = student[i];
            }
        }

        System.out.println("Student with the highest average:");
        highest.displayInfo();
    }
    public static void displayPassed(Student[] student) {

        boolean found = false;

        for (int i = 0; i < student.length; i++) {

            if (student[i].getAverage() >= 60) {
                student[i].displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed");
        }
    }
    public static void displayTotals(Student[] student) {

        int pass = 0;
        int fail = 0;

        for (int i = 0; i < student.length; i++) {

            if (student[i].getStatus().equalsIgnoreCase("Pass")) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.println("Passed students: " + pass);
        System.out.println("Failed students: " + fail);
    }


















        public static void main (String[]args){

        Scanner s = new Scanner(System.in);
         int n;
         int id;
         String name;
         double mathgrade;
         double sciencegrade;


           do {
               System.out.println("enter the number of students");
               n = s.nextInt();
               if (n <= 0)
                   System.out.println("number invalid , try again");

           }while(n <= 0);



         Student student [] = new Student[n];
            for (int i = 0; i < student.length ; i++) {

                boolean duplicate;
                do {
                    System.out.print("Enter student ID2: ");
                    id = s.nextInt();
                    duplicate = false;

                    for (int j = 0; j < i; j++) {

                        if (student[j].getId() == id) {
                            duplicate = true;
                            System.out.println("This ID already exists. Try again.");
                            break;
                        }
                    }

                } while (duplicate);
                s.nextLine();
                System.out.println("enter the name");
                 name = s.nextLine();
                do {

                    System.out.println("enter the math grade");
                    mathgrade=s.nextDouble();
                    if (mathgrade >100 || mathgrade < 0)
                     System.out.println("invalid! try again");

                }while(mathgrade >100 || mathgrade < 0);
                do {

                    System.out.println("enter the science grade");
                    sciencegrade = s.nextDouble();
                    if (sciencegrade>100 || sciencegrade < 0)
                     System.out.println("invalid! try again");

                }while(sciencegrade >100 || sciencegrade < 0);

                student[i] =new Student(id,name,mathgrade,sciencegrade);
            }


            int choice;

            do {
                System.out.println("\n===== STUDENT MENU =====");
                System.out.println("1. Display all students");
                System.out.println("2. Search student by ID");
                System.out.println("3. Update grades");
                System.out.println("4. Highest average");
                System.out.println("5. Display passed students");
                System.out.println("6. Pass/fail totals");
                System.out.println("0. Exit");

                System.out.print("Enter your choice: ");
                choice = s.nextInt();

                switch (choice) {

                    case 1:
                        displayAll(student);
                        break;

                    case 2:
                        searchStudent(student, s);
                        break;

                    case 3:
                        updateGrades(student, s);
                        break;

                    case 4:
                        highestAverage(student);
                        break;

                    case 5:
                        displayPassed(student);
                        break;

                    case 6:
                        displayTotals(student);
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } while (choice != 0);





    }// main
}// Main