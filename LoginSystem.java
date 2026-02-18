import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int savedStudentNumber = 189379;   
        String savedPassword = "Cuba2030"; 

        int enteredNumber;
        String enteredPassword;

        do {
            System.out.print("Enter student number: ");
            enteredNumber = input.nextInt();

            System.out.print("Enter password: ");
            enteredPassword = input.next();

        } while (enteredNumber != savedStudentNumber || 
                 !enteredPassword.equals(savedPassword));

        System.out.println("Access Granted");
    }
}
