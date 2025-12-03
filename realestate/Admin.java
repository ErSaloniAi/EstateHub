package realestate;

import dbms.dbms;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.*;

class AdminData {
    int id;
    String name;
    String phone;
    String email;
    String password;

    public AdminData(int id, String name, String phone, String email, String password) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;

    }
}
public class Admin {
    // Database connection
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    static ArrayList<AdminData> adminList = new ArrayList<>();
    static String sql;
     Admin(){
         adminList.add(new AdminData(1, "Saloni", "9429769132", "sgorsiya@gmail.com","gorsiya@s"));
         adminList.add(new AdminData(2, "Husain", "6353986953", "haghariya@gmail.com","aghariya@h"));
         adminList.add(new AdminData(3, "Naimish", "7984087441", "ngondaliya@gmail.com","gondaliya@n"));

     }
    // ========== Connect to Database ==========
    public static void connectDatabase() {
        try {
            String url = "jdbc:mysql://localhost:3307/real_estate";
            String user = "root";
            String pass = "";

            con = DriverManager.getConnection(url, user, pass);
//            System.out.println("Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println(" Database Connection Failed!");
            e.printStackTrace();
        }
    }

    // ========== Admin Login ==========
    public static void connectAsAdmin() {
        boolean found = false;
        try {
            Admin.connectDatabase();
            Admin a = new Admin();


            found = false;
            System.out.print("Enter your password: ");
            String password = sc.next();
            int choice = 0;
            int choice1 = 0;
            do {
            for (AdminData ad : adminList) {
                if (RealEstate.emailID.equalsIgnoreCase(ad.email) && password.equals(ad.password)) {
                    found = true;
                    System.out.println("\nYou are connected as an Administrator");
                    System.out.println("-------------------------------------------");
                    System.out.println("\n Welcome Admin " + ad.name + "!!!");
                    System.out.println("-------------------------------------------");

                        System.out.println("1. View Admin Details");
                        System.out.println("2. Add Admin");
                        System.out.println("3. Add Property");
                        System.out.println("4. Delete Property");
                        System.out.println("5. View Sold Properties");
                        System.out.println("6. View Commited Properties");
                        System.out.println("7. View Loan Details");
                        System.out.println("8.view Count of Property by city");
                         System.out.println("9.view contact of customer");
                        System.out.println("10. Exit");
                        choice1 = sc.nextInt();

                        switch (choice1) {
                            case 1:
                                Admin.viewAdminData();
                                break;
                            case 2:
                                Admin.addAdminData();
                                break;
                            case 3:
                                Admin.addProperty();
                                break;
                            case 4:
                                Admin.deleteProperty();
                                break;
                            case 5:
                                Admin.view_properties("sold");
                                break;
                            case 6:
                                Admin.view_properties("commited");
                                break;
                            case 7:
                                Admin.viewLoanDetail();
                                break;
                            case 8:
                                dbms.countPropertiesByCity();
                                break;
                            case  9:
                                dbms.getContacts();
                                break;
                            case 10:
                                System.out.println("Exiting...");
                                break;
                            default:
                                System.out.println("Enter valid choice");
                                break;
                        }

                }
            }
            } while (choice1 != 10);


        } catch (Exception e) {
            System.out.println(" Error during Admin login");
            e.printStackTrace();
        }
        if (!found) {
            System.out.println("not authorised admin");
        }
    }

    // ========== Insert Predefined Admin Data ==========
    public static void insertDefaultAdmins() {
        try {
            adminList.clear();

            String sql = "INSERT INTO admin1(aid, aName, aPhone, aEmailId,password) VALUES (?, ?, ?, ?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            for (AdminData ad : adminList) {
                pst.setInt(1, ad.id);
                pst.setString(2, ad.name);
                pst.setString(3, ad.phone);
                pst.setString(4, ad.email);
                pst.setString(5,ad.password);
                pst.executeUpdate();
            }

            System.out.println(" Default Admins Inserted Successfully!");
        } catch (SQLException e) {
            System.out.println(" Error inserting default admins");
            e.printStackTrace();
        }
    }

    // ========== View Admin Data ==========
    public static void viewAdminData() {
        try {
            if (con == null) connectDatabase();

            String query = "SELECT * FROM admin";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Admin Details ---");
            while (rs.next()) {
                System.out.println("ID    : " + rs.getInt("aid"));
                System.out.println("Name  : " + rs.getString("aname"));
                System.out.println("Phone : " + rs.getString("aphone"));
                System.out.println("Email : " + rs.getString("aemailid"));
                System.out.println("----------------------");
            }
        } catch (SQLException e) {
            System.out.println(" Error fetching admin data");
            e.printStackTrace();
        }
    }

    // ========== View Loan Details ==========
    public static void viewLoanDetail() {
        try {
            if (con == null) connectDatabase();

            String query = "SELECT * FROM loan";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Loan Details ---");
            while (rs.next()) {
                System.out.println("Loan ID         : " + rs.getInt("loanId"));
                System.out.println("Bank Name       : " + rs.getString("bankName"));
                System.out.println("Customer ID     : " + rs.getInt("customerId"));
                System.out.println("Property ID     : " + rs.getInt("propertyId"));
                System.out.println("Loan Amount     : " + rs.getBigDecimal("loanAmount"));
                System.out.println("Interest Rate   : " + rs.getBigDecimal("interestRate"));
                System.out.println("Tenure (Months) : " + rs.getInt("tenureMonths"));
                System.out.println("EMI Amount      : " + rs.getBigDecimal("emiAmount"));
                System.out.println("Loan Status     : " + rs.getString("loanStatus"));
                System.out.println("Sanction Date   : " + rs.getDate("sanctionDate"));
                System.out.println("Disbursement    : " + rs.getDate("disbursementDate"));
                System.out.println("Repayment Start : " + rs.getDate("repaymentStartDate"));
                System.out.println("Created At      : " + rs.getTimestamp("createdAt"));
                System.out.println("Updated At      : " + rs.getTimestamp("updatedAt"));
                System.out.println("----------------------");
            }
        } catch (SQLException e) {
            System.out.println(" Error fetching loan data");
            e.printStackTrace();
        }
    }

    // ========== Add New Admin ==========
    public static void addAdminData() {
        try {
            if (con == null) connectDatabase();

            System.out.print("Enter Admin Name: ");
            sc.nextLine(); // consume newline
            String name = sc.nextLine();

            System.out.print("Enter Admin Phone: ");
            String phone = sc.nextLine();

            System.out.print("Enter Admin Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            String query = "INSERT INTO admin(aName, aPhone, aEmailed, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, phone);
            pst.setString(3, email);
            pst.setString(4, pass);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                adminList.add(new AdminData(adminList.size() + 1, name, phone, email, "gorsiya@s"));
                System.out.println("Admin data inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println(" Error inserting admin data");
            e.printStackTrace();
        }
    }

    // ========== Add Property ==========
    public static void addProperty() {
        double area1 = 0;
        try {
            System.out.print("Enter Property Name: ");
            sc.nextLine(); // consume newline
            String name = sc.nextLine();

           try {
               System.out.print("Enter Area: ");
               area1 = sc.nextDouble();
           }catch (InputMismatchException ie){
               System.out.println("enter in the form of digit");
               area1 = sc.nextDouble();
           }
//            if(area.contentEquals())
               String area = area1 + " sq ft.";


            System.out.print("Enter Path: ");
            String path = sc.nextLine();


            String ext = Arrays.toString(path.split("."));

            System.out.print("Enter Facility: ");
            String facility = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            // ✅ Handle price safely
            double price = 0.0;
            while (true) {
                try {
                    System.out.print("Enter Price: ");
                    price = sc.nextDouble();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a numeric value.");
                    sc.nextLine(); // clear buffer
                }
            }

            String sql = "INSERT INTO properties (rName, rArea, rPath, rExtention, rFacility, rAddress, rPrice) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, area);
            pst.setString(3, path);
            pst.setString(4, ext);
            pst.setString(5, facility);
            pst.setString(6, address);
            pst.setDouble(7, price);

            int rows = pst.executeUpdate();
            System.out.println(rows > 0 ? " Property Added Successfully!" : " Failed to Add Property");

        } catch (SQLException e) {
            System.out.println(" Error adding property");
            e.printStackTrace();
        }
    }


    // ========== Delete Property ==========
    public static void deleteProperty() {
        try {
            String city = Customer.chooseCity();

            System.out.print("Enter Property ID to delete: ");
            int id = sc.nextInt();
            String sql = "DELETE FROM residential_" + city + "1 WHERE rId=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            System.out.println(rows > 0 ? " Property Deleted!" : "Property Not Found");
        } catch (SQLException e) {
            System.out.println(" Error deleting property");
            e.printStackTrace();
        }
    }

    // ========== View Properties (sold/committed) ==========
    public static void view_properties(String type) {
        try {
            if (type.equalsIgnoreCase("sold")) {
                sql = "SELECT * FROM sales_property";
            } else if (type.equalsIgnoreCase("commited")) {
                sql = "SELECT * FROM property_log";
            }
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            if(!rs.next())
                System.out.println("empty data");
            while (rs.next()) {
                if(!rs.next())
                    System.out.println("empty data");

                System.out.println("City: " + rs.getString("cityName") + "\t" +
                        "ID: " + rs.getInt("rId") + "\t" +
                        "Name: " + rs.getString("rName") + "\t" +
                        "Address: " + rs.getString("rAddress") + "\t" +
                        "Price: " + rs.getDouble("rPrice") + "\t" +
                        "Area: " + rs.getString("rArea") + "\t" +
                        "Facility: " + rs.getString("rFacility") + "\t" +
                        "Path: " + rs.getString("rPath"));
            }
        } catch (SQLException e) {
            System.out.println(" Error fetching properties");
            e.printStackTrace();
        }
    }
}
