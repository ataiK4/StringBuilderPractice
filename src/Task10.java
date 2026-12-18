import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int studentCount = 3;
        String[] names = new String[studentCount];
        int[] ages = new int[studentCount];
        double[] grades = new double[studentCount];
        double totalGrade = 0;

        for(int i = 0; i < studentCount; i++) {
            System.out.println("\nSTUDENT №" + (i + 1));

            System.out.print("Enter name: ");
            names[i] = scanner.nextLine();

            while(true) {
                System.out.print("Enter age: ");
                if(!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Enter a number.");
                    scanner.nextLine();
                    continue;
                }
                ages[i] = scanner.nextInt();
                scanner.nextLine();
                if(ages[i] <= 0) {
                    System.out.println("Age must be greater than 0.");
                    continue;
                }
                break;
            }

            while(true) {
                System.out.print("Enter grade: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Enter a number.");
                    scanner.nextLine();
                    continue;
                }
                grades[i] = scanner.nextDouble();
                scanner.nextLine();
                if (grades[i] < 0 || grades[i] > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                    continue;
                }
                break;
            }

            totalGrade += grades[i];
        }

        double averageGrade = totalGrade / studentCount;

        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");
        for(int i = 0; i < studentCount; i++) {
            report.append(i+1).append(". ").append(names[i]).append(" | ").append("Age: ").append(ages[i]).append(" | ").append("Grade: ").append(grades[i]).append("\n");
        }
        report.append("\n");
        report.append("Average grade: ").append(averageGrade);

        String finalReport = report.toString();
        System.out.println();
        System.out.println(finalReport);
    }
}
