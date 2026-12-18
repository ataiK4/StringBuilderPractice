import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Task 1
        StringBuilder empty = new StringBuilder();
        empty.append("Java");
        empty.append(" is");
        empty.append(" fun");
        System.out.println(empty);

        //Task 2
        StringBuilder love = new StringBuilder("I love programming");
        love.insert(7, "Java ");
        System.out.println(love);

        //Task 3
        StringBuilder helloworld = new StringBuilder("Hello beautiful world");
        helloworld.delete(6, 16);
        System.out.println(helloworld);

        //Task 4
        StringBuilder lovePy = new StringBuilder("I love Pythin");
        lovePy.setCharAt(11, 'o');
        System.out.println(lovePy);

        //Task 5
        System.out.print("Enter word: ");
        StringBuilder reversed = new StringBuilder(scanner.nextLine());
        reversed.reverse();
        System.out.println("Reversed: " + reversed);

        //Task 6
        StringBuilder result1 = new StringBuilder();
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        if(n < 1) {
            System.out.println("Invalid number.");
            return;
        }
        for (int i = 1; i <= n; i++) {
            result1.append(i);
            if (i < n) {
                result1.append(", ");
            }
        }
        System.out.println("Result: " + result1);

        //Task 7
        System.out.print("Enter a sentence: ");
        StringBuilder sentence = new StringBuilder(scanner.nextLine());

        for(int i = sentence.length() - 1; i >= 0; i--) {
            if(sentence.charAt(i) == ' ')
                sentence.deleteCharAt(i);
        }
        System.out.println("Result: " + sentence);

        //Task 8
        System.out.print("Enter text: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());

        for(int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(Character.isDigit(c))
                text.setCharAt(i, '*');
        }
        System.out.println("Result: " + text);
    }
}
