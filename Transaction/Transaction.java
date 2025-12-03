package Transaction;
import realestate.*;
import Connection.*;
import dbms.*;
//import Transaction.*;
import java.io.*;
import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

import static realestate.RealEstate.emailID;


class Loan extends CreateConnection {
          static double loanAmount;
//        static PropertyBST bst = new PropertyBST();
            static String cName;
          // Make loan creation synchronized
          public synchronized static void createLoan(String cityName) {
              if (cityName == null || cityName.isEmpty()) {
                  System.out.println("Error: City name cannot be null or empty.");
                  return;
              }

              Scanner sc = Transactions.sc; // reuse same Scanner

              try {
                  // 1. Choose Bank
                  String bankName = null;
                  double interestRate = 0.0;
                  int customerId = 0;

                  System.out.println("We have 3 banks to start loan if you are interested choose any one:");
                  System.out.println("1. Saurastra bank (8.75%)");
                  System.out.println("2. HDFC bank (9.75%)");
                  System.out.println("3. Karnavati bank (8.95%)");

                  int choice;
                  try {
                      choice = sc.nextInt();
                  } catch (InputMismatchException ime) {
                      System.out.println("Invalid input! Please enter a number (1-3).");
                      sc.nextLine(); // clear buffer
                      return;
                  }

                  switch (choice) {
                      case 1 -> {
                          bankName = "Saurastra bank";
                          interestRate = 8.75;
                      }
                      case 2 -> {
                          bankName = "HDFC bank";
                          interestRate = 9.75;
                      }
                      case 3 -> {
                          bankName = "Karnavati bank";
                          interestRate = 8.95;
                      }
                      default -> {
                          System.out.println("Invalid choice! Loan process cancelled.");
                          return;
                      }
                  }

                  // DB Connection
                      String sql = "SELECT cEmail FROM customer";
                      PreparedStatement pst = con.prepareStatement(sql);
                      ResultSet rs = pst.executeQuery();

                      boolean found = false; // flag to check if email exists

                      while (rs.next()) {
                          String email = rs.getString("cEmail");

                          if (email != null && email.equalsIgnoreCase(emailID)) {
                              found = true;

                              String sql1 = "SELECT cName FROM customer WHERE cEmail = ?";
                              PreparedStatement pst1 = con.prepareStatement(sql1);
                              pst1.setString(1, emailID);   // set the parameter

                              ResultSet rs1 = pst1.executeQuery();
                              if (rs1.next()) {   // check if we got a record
                                  cName = rs1.getString("cName");
                              }

                              rs1.close();
                              pst1.close();
                              break;   // stop once found
                          } else {
                              cName = RealEstate.name;
                          }
                      }

                      //cName = RealEstate.name;

                          // Fetch customerId
                          String sql1 = "SELECT customerId FROM customer WHERE cName = ?";
                          try (PreparedStatement ps = con.prepareStatement(sql1)) {
                              ps.setString(1, cName);
                              try (ResultSet rs2 = ps.executeQuery()) {
                                  if (rs2.next()) {
                                      customerId = rs2.getInt("customerId");
                                      System.out.println("Customer ID: " + customerId);
                                  } else {
                                      System.out.println("No customer found with name: " + cName);
                                      return;
                                  }
                              }
                          }

                          // Loan amount from property selection
                          double loanAmount = dbms.price;

                          // Loan details
                          System.out.println("Your total payment (including 1.5% brokerage):");
                          double totalAmount = loanAmount * 1.015;
                          System.out.println("Total amount: " + totalAmount);

                          System.out.print("Enter Tenure in Months: ");
                          int tenureMonths;
                          try {
                              tenureMonths = sc.nextInt();
                          } catch (InputMismatchException ime) {
                              System.out.println("Invalid tenure entered! Must be a number.");
                              sc.nextLine();
                              return;
                          }

                          double monthlyRate = (interestRate / 100) / 12;
                          double emiAmount = (totalAmount * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) /
                                  (Math.pow(1 + monthlyRate, tenureMonths) - 1);

                          java.sql.Date today = new java.sql.Date(System.currentTimeMillis());

                          // Insert loan data
                          String sql2 = "INSERT INTO loan (bankName, customerId, propertyId, loanAmount, interestRate, tenureMonths, emiAmount, loanStatus, sanctionDate, disbursementDate, repaymentStartDate) "
                                  + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                          try (PreparedStatement pst2 = con.prepareStatement(sql2)) {
                              pst2.setString(1, bankName);
                              pst2.setInt(2, customerId);
                              pst2.setInt(3, dbms.id);
                              pst2.setDouble(4, loanAmount);
                              pst2.setDouble(5, interestRate);
                              pst2.setInt(6, tenureMonths);
                              pst2.setDouble(7, emiAmount);
                              pst2.setString(8, "Pending");
                              pst2.setDate(9, today);
                              pst2.setDate(10, today);
                              pst2.setDate(11, today);

                              int rows = pst2.executeUpdate();
                              if (rows > 0) {
                                  System.out.println("Loan created successfully for Customer ID: " + customerId + " and Property ID: " + dbms.id);
                                  System.out.println("Bank: " + bankName + " | Loan Amount: " + loanAmount + " | EMI: " + emiAmount);
                              } else {
                                  System.out.println("Failed to create loan! Please try again.");
                              }
                              // Create a separate file for loan details
                              File loanFile = new File("transaction" +Customer.cityName + ".txt");

                              try (FileOutputStream fos = new FileOutputStream(loanFile, true)) {
                                  String header = "\n================ Bank Loan Details ================\n";
                                  String loanLine = "Bank: " + bankName +
                                          " | Loan Amount: " + loanAmount +
                                          " | EMI: " + emiAmount + "\n";

                                  fos.write(header.getBytes());
                                  fos.write(loanLine.getBytes());
                                  fos.flush();
                                    fos.close();

                                    System.out.println("✅ Bank loan details written to " + loanFile.getName());

                              } catch (IOException ioe) {
                                  System.out.println("❌ Error writing bank loan details: " + ioe.getMessage());
                              }


                          }catch (Exception e) {
                              throw new RuntimeException(e);
                          }




                  } catch (InputMismatchException ime) {
                      System.out.println("Invalid input! Please enter a valid amount.");
                      Transactions.sc.nextLine(); // clear buffer
                  } catch (Exception e) {
                      System.out.println("Error in loan transaction: " + e.getMessage());
                      e.printStackTrace();
                  }
              }



        }
class POA {

    // File writing safely
    public static void poa() {
        try {
            Scanner sc = Transactions.sc;

            System.out.println("Your total payment to give us (including 1.5% brokerage):");
            double totalAmount = dbms.price * 1.015;
            System.out.println("Enter amount: " + totalAmount);

            int amount = sc.nextInt();

            if (amount == (int) totalAmount) {
                System.out.println("Payment successful ✅");

                // File writing after successful payment
                File loanFile = new File("transaction" + ".txt");

                try (FileOutputStream fos1 = new FileOutputStream(loanFile, true)) {
                    String header = "\n================ Bank Loan Details ================\n";
                    String Line = null;

                   fos1.write(Line.getBytes());

                    System.out.println("✅ Bank loan details written to " + loanFile.getName());
                    fos1.close();
                } catch (IOException ioe) {
                    System.out.println("❌ Error writing bank loan details: " + ioe.getMessage());
                }
            }
            }catch (Exception e) {
                    System.out.println("Error in POA transaction: " + e.getMessage());
                    e.printStackTrace();
                }


    }
}