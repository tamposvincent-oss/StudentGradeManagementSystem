package studentsgrade ;
import java.util.* ;
public class StudensGrade {

    static Scanner nako = new Scanner(System.in);

    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<String> ids = new ArrayList<>();
    static ArrayList<Double> averages = new ArrayList<>();
    static ArrayList<String> remarks = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = nako.nextInt();

            if (choice == 1) {
                addStudent();
            } else if (choice == 2) {
                viewStudents();
            } else if (choice == 3) {
                System.out.println("Program ended.");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    static void showMenu() {
        System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
    }

    static void addStudent() {
        nako.nextLine(); 

        System.out.print("Enter ID: ");
        String id = nako.nextLine();

        System.out.print("Enter Name: ");
        String name = nako.nextLine();

        double total = 0;

        for (int i = 1; i <= 3; i++) {
            double grade;

            do {
                System.out.print("Enter grade " + i + ": ");
                grade = nako.nextDouble();

                if (grade < 0 || grade > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                }

            } while (grade < 0 || grade > 100);

            total += grade;
        }

        double average = total / 3;
        String remark = getRemark(average);

        ids.add(id);
        names.add(name);
        averages.add(average);
        remarks.add(remark);

        System.out.println("Student added successfully!");
    }

    static String getRemark(double avg) {
        if (avg >= 90)
            return "Excellent";
        else if (avg >= 80)
            return "Very Good";
        else if (avg >= 70)
            return "Good";
        else if (avg >= 60)
            return "Needs Improvement";
        else
            return "Fail";
    }

    static void viewStudents() {
        if (names.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n---------------------------------------------");
        System.out.printf("%-8s %-15s %-8s %-15s%n",
                "ID", "Name", "Average", "Remark");
        System.out.println("---------------------------------------------");

        for (int i = 0; i < names.size(); i++) {
            System.out.printf("%-8s %-15s %-8.2f %-15s%n",
                    ids.get(i),
                    names.get(i),
                    averages.get(i),
                    remarks.get(i));
        }

        System.out.println("---------------------------------------------");
    }
}