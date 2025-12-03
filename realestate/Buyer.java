package realestate;
import Connection.CreateConnection;
import dbms.dbms;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Buyer {
     public static String cityName = null;
     static Scanner sc = new Scanner(System.in);

     public void buyer(String cityName) throws SQLException {
         int i = 0;
         try {
             System.out.println("---------------view all properties of " + cityName.toUpperCase() + "---------------");
             CreateConnection.connectDatabase();
             // Load properties safely
             try {
                 Property.loadFromDatabase(cityName);
             } catch (SQLException e) {
                 System.out.println(" Database error while loading properties: " + e.getMessage());
                 return; // exit method if DB fails
             }
             int i1 = 0;

             do {
                 System.out.println("\n--- Property Menu ---");
                 System.out.println("1. View Cheapest Property (Per City)");
                 System.out.println("2. Search Property by Budget");
                 System.out.println("3. Show All Properties Prices & ID");
                 System.out.println("4. Exit");
                 System.out.print("Enter your choice: ");

                 try {
                     i1 = sc.nextInt();
                     sc.nextLine(); // Clear buffer

                     switch (i1) {
                         case 1:
                             dbms.LowestPriceDynamicFetcher();
                             break;

                         case 2:
                             dbms.SearchPropertiesByBudgetCaller();
                             break;

                         case 3:
                             dbms.ShowAllPropertiesPricesCaller();
                             break;

                         case 4:
                             System.out.println("Exiting menu...");
                             break;

                         default:
                             System.out.println("Invalid input! Please enter a number between 1-5.");
                     }

                 } catch (InputMismatchException e) {
                     System.out.println("Invalid input! Please enter a number.");
                     sc.nextLine(); // clear invalid input
                 }

             } while (i1 != 4);

         } catch (Exception e) {
             throw new RuntimeException(e);
         }
             System.out.println("1.Residential\n2.Commercial\n3.Industrial");
             System.out.println("\n");
             int c1 = -1;
             try {
                 c1 = sc.nextInt();
             } catch (Exception e) {
                 System.out.println(" Invalid input! Please enter a valid number.");
                 sc.nextLine(); // clear buffer
                 return;
             }
             switch (c1){
                 case 1:
                     System.out.println("Enter your choice \n1.Flat\n2.Bungalow\n3.tenement\n4.villa\n5.raw-house");

                     int c2 = -1;
                     try {
                         c2 = sc.nextInt();
                     } catch (Exception e) {
                         System.out.println(" Invalid input! Please enter a valid number.");
                         sc.nextLine(); // clear buffer
                         return;
                     }

                     switch (c2) {
                         case 1:
                             try {
                                 dbms.Sales_Data(cityName, "flat");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Flat data: " + e.getMessage());
                             }
                             break;

                         case 2:
                             try {
                                 dbms.Sales_Data(cityName, "bungalow");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Bungalow data: " + e.getMessage());
                             }
                             break;

                         case 3:
                             try {
                                 dbms.Sales_Data(cityName, "tenement");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Tenement data: " + e.getMessage());
                             }
                             break;

                         case 4:
                             try {
                                 dbms.Sales_Data(cityName, "villa");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Villa data: " + e.getMessage());
                             }
                             break;

                         case 5:
                             try {
                                 dbms.Sales_Data(cityName, "raw-house");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Raw-house data: " + e.getMessage());
                             }
                             break;

                         default:
                             System.out.println("⚠️ Invalid choice. Please select between 1-5.");
                     }
                     break;
                 case 2:

                     System.out.println("1.Retail space\n2.Office space\n3.clinic\n4.hotel");
                     int c3 = -1;
                     try {
                         c3 = sc.nextInt();
                     } catch (Exception e) {
                         System.out.println(" Invalid input! Please enter a valid number.");
                         sc.nextLine(); // clear buffer
                         return;
                     }

                     switch (c3) {
                         case 1:
                             try {
                                 dbms.Sales_Data(cityName, "Office");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Flat data: " + e.getMessage());
                             }
                             break;

                         case 2:
                             try {
                                 dbms.Sales_Data(cityName, "Shop");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Bungalow data: " + e.getMessage());
                             }
                             break;

                         case 3:
                             try {
                                 dbms.Sales_Data(cityName, "mall");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Tenement data: " + e.getMessage());
                             }
                             break;

                         case 4:
                             try {
                                 dbms.Sales_Data(cityName, "Showroom");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Villa data: " + e.getMessage());
                             }
                             break;

                             default:
                             System.out.println("⚠️ Invalid choice. Please select between 1-5.");
                     }
                     break;
                 case 3:
                     System.out.println("1.Retail space\n2.Office space\n3.clinic\n4.hotel");
                     int c4 = -1;
                     try {
                         c4 = sc.nextInt();
                     } catch (Exception e) {
                         System.out.println(" Invalid input! Please enter a valid number.");
                         sc.nextLine(); // clear buffer
                         return;
                     }

                     switch (c4) {
                         case 1:
                             try {
                                 dbms.Sales_Data(cityName, "warehouse");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Flat data: " + e.getMessage());
                             }
                             break;

                         case 2:
                             try {
                                 dbms.Sales_Data(cityName, "factory");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Bungalow data: " + e.getMessage());
                             }
                             break;

                         case 3:
                             try {
                                 dbms.Sales_Data(cityName, "manufacturing");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Tenement data: " + e.getMessage());
                             }
                             break;

                         case 4:
                             try {
                                 dbms.Sales_Data(cityName, "workshop");
                             } catch (Exception e) {
                                 System.out.println(" Error fetching Villa data: " + e.getMessage());
                             }
                             break;

                         default:
                             System.out.println("⚠️ Invalid choice. Please select between 1-5.");
                     }
                     break;
         }
              }
     }
