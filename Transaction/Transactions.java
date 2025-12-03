package Transaction;

import realestate.Customer;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Transactions {
        static Scanner sc = new Scanner(System.in);

        public static void transaction() {
            try {
                System.out.println("Choose your type of transaction\n1. Loan\n2. POA");

                int c;
                try {
                    c = sc.nextInt();
                } catch (InputMismatchException ime) {
                    System.out.println("Invalid input! Please enter numbers only.");
                    sc.nextLine(); // clear buffer
                    return;
                }

                switch (c) {
                    case 1:
                        // Start loan process in a thread
                        Thread loanThread = new Thread(() -> {
                            try {
                                Loan.createLoan(Customer.cityName);
                            } catch (Exception e) {
                                System.out.println("Error while processing loan: " + e.getMessage());
                            }
                        });
                        loanThread.start();
                        try {
                            loanThread.join(); // wait until loan thread finishes
                        } catch (InterruptedException ie) {
                            System.out.println("Loan process was interrupted.");
                            Thread.currentThread().interrupt(); // restore interrupt status
                        }
                        break;

                    case 2:
                        try {
                            POA.poa();
                        } catch (Exception e) {
                            System.out.println("Error while processing POA: " + e.getMessage());
                        }
                        break;

                    default:
                        System.out.println("Invalid choice! Please select 1 or 2.");
                }
            } catch (Exception e) {
                System.out.println("Unexpected error in transaction: " + e.getMessage());
            }
        }
    }
