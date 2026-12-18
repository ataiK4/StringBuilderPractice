import java.util.Scanner;
public class Task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder text1 = new StringBuilder("Hello");
        while(true) {
            System.out.println("===== TEXT EDITOR =====\n" +
                    "1. Append text\n" +
                    "2. Insert text\n" +
                    "3. Delete character\n" +
                    "4. Reverse text\n" +
                    "5. Show text\n" +
                    "6. Exit");
            System.out.print("Choose: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.nextLine();
                continue;
            }

            int c = scanner.nextInt();
            scanner.nextLine();
            switch (c) {
                case 1:
                    System.out.print("Enter a text: ");
                    text1.append(scanner.nextLine());
                    break;
                case 2:
                    int index1;
                    while(true) {
                        System.out.print("Enter a position: ");
                        if(!scanner.hasNextInt()) {
                            System.out.println("Enter a number.");
                            scanner.nextLine();
                            continue;
                        }
                        index1 = scanner.nextInt();
                        scanner.nextLine();
                        if(index1 < 0 || index1 > text1.length()) {
                            System.out.println("Index must be from 0 to " + text1.length());
                            continue;
                        }
                        break;
                    }
                    System.out.print("Enter a text: ");
                    text1.insert(index1, scanner.nextLine());
                    break;
                case 3:
                    int index2;
                    System.out.print("Enter an index: ");
                    while(true) {
                        if(!scanner.hasNextInt()) {
                            System.out.println("Enter a number.");
                            continue;
                        }
                        index2 = scanner.nextInt();
                        scanner.nextLine();
                        if(index2 < 0 || index2 >= text1.length()) {
                            System.out.println("Index must be from 0 to " + text1.length());
                            continue;
                        }
                        break;
                    }
                    text1.deleteCharAt(index2);
                    break;
                case 4:
                    text1.reverse();
                    System.out.println("The text is reversed.");
                    break;
                case 5:
                    System.out.println(text1);
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid input.");
                    break;
            }
        }
    }
}
