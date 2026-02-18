import java.util.Scanner;

public class WhileCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        int counter = 1;

        while (counter <= num) {
            System.out.print(counter + " ");
            counter++;
        }
    }
}
