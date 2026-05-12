import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();

        while (true) {

            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Total Expense");
            System.out.println("4. Exit");

            System.out.print("Choose Option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Expense Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    expenses.add(new Expense(title, amount));

                    System.out.println("Expense Added Successfully!");
                    break;

                case 2:

                    if (expenses.isEmpty()) {
                        System.out.println("No Expenses Found!");
                    } else {

                        System.out.println("\n===== All Expenses =====");

                        for (int i = 0; i < expenses.size(); i++) {

                            Expense e = expenses.get(i);

                            System.out.println((i + 1) + ". "
                                    + e.title + " - ₹" + e.amount);
                        }
                    }
                    break;

                case 3:

                    double total = 0;

                    for (Expense e : expenses) {
                        total += e.amount;
                    }

                    System.out.println("Total Expense: ₹" + total);
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
