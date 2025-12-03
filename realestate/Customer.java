 package realestate;
import FileConcate.FileMerger;
import dbms.*;
import Connection.*;
import Transaction.Transactions;
import mail.*;
import java.io.*;
import java.sql.*;
import java.util.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

import java.io.*;
import java.sql.*;
import java.util.*;

 public class Customer extends CreateConnection{
     public static String cityName;
     static Scanner sc = new Scanner(System.in);
     static String type;

     // -------------------- Main Process --------------------
     public static void process() throws SQLException {
         int choice1 = 0;
         do {
             try {
                 System.out.println("1. View details of admin");
                 System.out.println("2. Connect as Buyer/Seller");
                 System.out.println("3. Exit");

                 if (!sc.hasNextInt()) { // Validate menu input
                     System.out.println(" Invalid input! Enter numbers only.");
                     sc.nextLine(); // clear buffer
                     continue;
                 }
                 choice1 = sc.nextInt();

                 Buyer b = new Buyer();

                 switch (choice1) {
                     case 1: // View Admin Details
                         try {
                             Admin.viewAdminData();
                         } catch (Exception ex) {
                             System.out.println(" Unexpected error in Admin view: " + ex.getMessage());
                         }
                         break;

                     case 2: // Buyer/Seller
                         try {
                             System.out.println("1. Buyer\n2. Seller");
                             if (!sc.hasNextInt()) {
                                 System.out.println(" Invalid input! Enter 1 or 2 only.");
                                 sc.nextLine();
                                 break;
                             }
                             int choice2 = sc.nextInt();

                             switch (choice2) {
                                 case 1: // Buyer Flow
                                     type = "buyer";
                                     cityName = Customer.chooseCity();
                                     try {
                                         b.buyer(cityName);
                                         Customer.customer_details();
                                         Transactions.transaction();
                                         FileMerger.mergeFiles(cityName);
//                                         Object GmailSenderMain;
                                        GmailSender.gmail();
                                     } catch (SQLException e) {
                                         System.out.println(" Database error in Buyer flow: " + e.getMessage());
                                     } catch (Exception e) {
                                         System.out.println(" Unexpected error in Buyer flow: " + e.getMessage());
                                     }
                                     break;

                                 case 2: // Seller Flow
                                     type = "seller";
                                     String cityName1 = Customer.chooseCity();
                                     try {
                                         Seller.seller_Residential(cityName1);
                                     } catch (Exception e) {
                                         System.out.println(" Unexpected error in Seller flow: " + e.getMessage());
                                     }
                                     break;

                                 default:
                                     System.out.println(" Invalid choice! Enter 1 (Buyer) or 2 (Seller).");
                             }
                         } catch (Exception e) {
                             System.out.println(" Error in Buyer/Seller selection: " + e.getMessage());
                             sc.nextLine();
                         }
                         break;

                     case 3:
                         System.out.println("Exiting system...");
                         break;

                     default:
                         System.out.println(" Enter valid choice (1-4).");
                 }

             } catch (Exception e) {
                 System.out.println(" Unexpected Error: " + e.getMessage());
                 sc.nextLine(); // clear invalid input if any
             }
         } while (choice1 != 3);
     }

     // -------------------- Choose City --------------------
     public static String chooseCity() {
         while (true) {
             try {
                 System.out.println("Enter your city to buy\n1.Ahmedabad\n2.Rajkot\n3.Surat\n4.Vadodara\n5.Bhavnagar");

                 if (!sc.hasNextInt()) {
                     System.out.println(" Invalid input! Please enter a number.");
                     sc.nextLine();
                     continue;
                 }
                 int choice3 = sc.nextInt();

                 switch (choice3) {
                     case 1: return "ahmedabad";
                     case 2: return "rajkot";
                     case 3: return "surat";
                     case 4: return "vadodara";
                     case 5: return "bhavnagar";
                     default:
                         System.out.println(" Invalid city choice! Try again.");
                 }
             } catch (Exception e) {
                 System.out.println(" Unexpected error selecting city: " + e.getMessage());
                 sc.nextLine();
             }
         }
     }

     // -------------------- Customer Details --------------------
     public static void customer_details() {
//         Connection con = null;
         PreparedStatement pst = null;
//         FileOutputStream fos = null;

         try {
            connectDatabase();
             String sql = "INSERT INTO customer (cName, cPhone, cEmail, cAddress, cCity, cState, cAge, cOccupation, cIncome, type) "
                     + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
             pst = con.prepareStatement(sql);

             System.out.println("-------- Enter Customer Details --------");

             pst.setString(1, RealEstate.name);
             pst.setString(2, RealEstate.mobileNumber);
             pst.setString(3, RealEstate.emailID);

             sc.nextLine(); // consume leftover newline

             System.out.print("Enter Address: ");
             String address = sc.nextLine();
             pst.setString(4, address);

             System.out.print("Enter City: ");
             String city = sc.next();
             pst.setString(5, city);

             System.out.print("Enter State (Press Enter for Gujarat): ");
             sc.nextLine();
             String state = sc.nextLine();
             if (state.trim().isEmpty()) state = "Gujarat";
             pst.setString(6, state);

             System.out.print("Enter Age: ");
             int age = (sc.hasNextInt()) ? sc.nextInt() : 25;
             if (age <= 0) age = 25;
             pst.setInt(7, age);

             System.out.print("Enter Occupation: ");
             String occupation = sc.next();
             pst.setString(8, occupation);

             System.out.print("Enter Annual Income: ");
             double income = (sc.hasNextDouble()) ? sc.nextDouble() : 0.0;
             pst.setDouble(9, income);

             pst.setString(10, type);

             pst.executeUpdate();
             System.out.println("✅ Customer details inserted into DB.");
             // Create HashMap for customer details
             HashMap<String, String> customer = new HashMap<>();

             customer.put("Name", RealEstate.name);
             customer.put("Phone", RealEstate.mobileNumber);
             customer.put("Email", RealEstate.emailID);
             customer.put("Address", address);
             customer.put("City", city);
             customer.put("State", state);
             customer.put("Age", String.valueOf(age));
             customer.put("Occupation", occupation);
             customer.put("Income", String.valueOf(income));
             customer.put("Type", type);
             File f = new File("CustomerFile_"+Customer.cityName);

             try (FileOutputStream fos = new FileOutputStream(f,true)) {

                 fos.write("\n--- Customer Details ---\n".getBytes());

                 for (Map.Entry<String, String> entry : customer.entrySet()) {
                     String line = entry.getKey() + ": " + entry.getValue() + "\n";
                     fos.write(line.getBytes());
                 }

                 fos.flush();
                 System.out.println("Customer Details Saved Successfully ✅");

             } catch (Exception e) {
                 System.out.println("Error: " + e.getMessage());
             }

             System.out.println("✅ Customer details saved to file.");


         } catch (SQLException e) {
             System.out.println(" Database Error: " + e.getMessage());
         } catch (Exception e) {
             System.out.println(" Unexpected Error: " + e.getMessage());
         } finally {
             try {
//                 if (fos != null) fos.close();
                 if (pst != null) pst.close();
//                 if (con != null) con.close();
             } catch (Exception e) {
                 System.out.println("⚠️ Error closing resources: " + e.getMessage());
             }
         }
     }
 }


 class Seller extends CreateConnection{

     static Scanner sc = new Scanner(System.in);
     static HashMap<String, Details> ha = new HashMap<>();
     static int i = 1;

     public static void seller_Residential(String cityName) {
         try {
             System.out.println("--------------- Add your property in " + cityName.toUpperCase() + " ---------------");
             String rName = null;

             System.out.println("choose property name \n1.Flat\n2.Bungalow\n3.Tenement\n4.Villa\n5.Row-House: ");
             int c = sc.nextInt();
             switch (c) {
                 case 1:
                     rName = "flat";
                     break;
                 case 2:
                     rName = "bungalow";
                     break;
                 case 3:
                     rName = "tenement";
                     break;
                 case 4:
                     rName = "villa";
                     break;
                 case 5:
                     rName = "raw-house";
                     break;
                 default:
                     System.out.println("choose valid choice");
             }

             System.out.println("Enter property area : ");
             sc.nextLine(); // consume newline
             String Area = sc.next();
             String rArea = sc.nextLine().concat("sq ft");

             System.out.println("Enter property price: ");
             double rPrice = sc.nextDouble();

             System.out.println("Enter property address: ");
             sc.nextLine(); // consume newline
             String rAddress = sc.nextLine();

             System.out.println("Enter image file path (e.g., C:\\resident (20).jpg): ");
             String rPath = sc.nextLine();
             ++i;

             // extension from path
             String rExtention = rPath.substring(rPath.lastIndexOf("."));
             File imageFile = new File("C:\\resident (" + i + ").jpg");

             if (!imageFile.exists()) {
                 System.out.println("File not found: " + imageFile.getAbsolutePath());
             }

             FileInputStream imageStream1 = null;
             try {
                 imageStream1 = new FileInputStream(imageFile);
             } catch (FileNotFoundException e) {
                 System.out.println("Error: Image file not found!");
                 return;
             }

             // facilities
             System.out.println("Enter facilities (comma separated): ");
             String rFacility = sc.nextLine();

             // seller details from RealEstate class
             String sellerName = RealEstate.name;
             String contact = RealEstate.mobileNumber;
             System.out.println("enter your present address:");
             String address = sc.next();
             // brokerage calculation
             double totalPrice = rPrice * 0.015;
             System.out.println("enter my brokerage which is: " + totalPrice);
             double brokerage = sc.nextDouble();
             if (brokerage == totalPrice) {
                 System.out.println("your property is committed");
             } else {
                 System.out.println("your property is not committed, please enter valid brokerage");
                 brokerage = sc.nextDouble();
                 if (brokerage != totalPrice) {
                     System.out.println("Brokerage mismatch again. Exiting...");
                     return;
                 }
             }

             Details d = new Details(rName, rAddress, rPrice,sellerName,contact,address, rArea, rFacility, rPath);
             ha.put(cityName, d);

             // database operations
             try {
                 String sql2 = "{call insertResidentialData(?,?,?,?,?,?,?,?,?,?,?,?)}";
                 CallableStatement cst = con.prepareCall(sql2);

                 cst.setString(1, cityName);
                 cst.setString(2, rName);
                 cst.setString(3, rAddress);
                 cst.setDouble(4, rPrice);
                 cst.setString(5, rArea);
                 cst.setString(6, rFacility);
                 cst.setBlob(7, imageStream1);
                 cst.setString(8, rPath);
                 cst.setString(9, rExtention);
                 cst.setString(10,sellerName);
                 cst.setString(11,contact);
                 cst.setString(12,address);

                 int r = cst.executeUpdate();
                 if (r > 0)
                     System.out.println(" Property added successfully in " + cityName.toUpperCase());
                 else
                     System.out.println(" Property insertion failed.");
             } catch (SQLException e) {
                 System.out.println("Database error while inserting property: " + e.getMessage());
             }

             // file writing
             try {
                 int i1 = 2;
                 File f = new File(cityName + i1 + ".txt");
                 f.createNewFile();

                 try (FileOutputStream fos = new FileOutputStream(f)) {
                     // Header
                     String header = String.format(
                             "%-15s %-5s %-15s %-35s %-30s %-45s %-12s%n",
                             "Property", "ID", "Area", "Image Path", "Facilities", "Address", "Price"
                     );
                     fos.write(header.getBytes());
                     fos.write("-------------------------------------------------------------------------------------------------------------\n".getBytes());

                     // Iterator + while loop
                     Iterator<Map.Entry<String, Details>> itr = ha.entrySet().iterator();
                     while (itr.hasNext()) {
                         Map.Entry<String, Details> entry = itr.next();
                         Details d1 = entry.getValue();

                         String line = String.format(
                                 "%-15s %-5d %-15s %-35s %-30s %-45s %-12.2f%n",
                                 entry.getKey(),
                                 d1.getId(),
                                 d1.getArea(),
                                 d1.getPath(),
                                 d1.getFacility(),
                                 d1.getAddress(),
                                 d1.getPrice()
                         );
                         fos.write(line.getBytes());
                     }
                     fos.flush();
                 } catch (IOException e) {
                     System.out.println("Error while writing to file: " + e.getMessage());
                 }
             } catch (IOException e) {
                 System.out.println("Error while creating file: " + e.getMessage());
             }

         } catch (Exception e) {
             System.out.println("Unexpected error: " + e.getMessage());
             e.printStackTrace();
         }
     }
 }