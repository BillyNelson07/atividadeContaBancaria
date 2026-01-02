import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int acNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter account holder: ");
        String acHolder = sc.nextLine();

        System.out.print("Is there a initial deposit (y/n)? ");
        String response = sc.next();
        Account newAccount;

        if(response.equals("y")){
            System.out.print("Enter the initial deposit value: ");
            double inDeposit = sc.nextDouble();
            newAccount = new Account(acNumber, acHolder, inDeposit);
        }else{
            newAccount = new Account( acNumber, acHolder);
        };

        System.out.println("Account data:");
        System.out.print(newAccount.responseToString());

        System.out.println();

        System.out.print("Enter a deposit value: ");
        newAccount.deposit(sc.nextDouble());
        System.out.print("Updated account data: ");
        System.out.print(newAccount.responseToString());

        System.out.println();

        System.out.print("Enter a withdraw value: ");
        newAccount.withdraw(sc.nextDouble());
        System.out.print("Updated account data: ");
        System.out.print(newAccount.responseToString());

        sc.close();

    }
}