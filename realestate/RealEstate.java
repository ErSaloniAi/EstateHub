package realestate;
import  Transaction.*;
import Connection.*;
import java.io.IOException;
import java.sql.*;
import java.util.Scanner;
import Msg.SplashScreen;
import static realestate.Admin.adminList;

public class RealEstate extends CreateConnection {
    static Scanner sc = new Scanner(System.in);
    public static String fn, ln, name, emailID, mobileNumber;
    static String arr[];
//     static Connection con;
    public static int  fl = 0;


    protected void register() throws SQLException {
        boolean flag;
        connectDatabase();
        try {
            System.out.println("Please Enter your First Name");
            fn = sc.next().trim();
            System.out.println("Please Enter your Last Name");
            ln = sc.next().trim();
            name = fn.concat(ln);

            // Email validation


            // Mobile validation
            do {
                System.out.println("Please Enter your Mobile Number");
                mobileNumber = sc.next().trim();
                flag = mobileNumber.matches("^[6-9]\\d{9}$");
                if (!flag) {
                    System.out.println("Invalid mobile number");
                }
            } while (!flag);
            Customer.process();
        } catch (Exception e) {
            System.out.println("Error during login: " + e.getMessage());
        }
    }
    public void login(String emailID) throws SQLException {
        connectDatabase();

        String sql = "SELECT cEmail FROM customer";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        boolean found = false;
        while (rs.next()) {

            String email = rs.getString("cEmail");


            if (email != null && email.equalsIgnoreCase(emailID)) {
                found = true;
                fl = 1;
                ;
                Customer.process();
                break; // stop once found
            }
        }

        if (!found) { // only after checking all rows
            System.out.println("Not registered customer, please login first");

            boolean flag = false;
            do {
                System.out.println("Please Enter your Email ID");
                emailID = sc.next().trim();

                    flag = emailID.endsWith("@gmail.com");
                    if (!flag) {
                        System.out.println("Invalid email ID");
                    } else {
                        login(emailID); // recursive retry
                    }

            }
            while (!flag);
        }
    }

        public static void main (String[]args) throws SQLException, IOException {
            Scanner sc = new Scanner(System.in);
            SplashScreen.pop();

            boolean flag;
            try {
                System.out.println("---------------------------------------");
                System.out.println("* Welcome to Real_Estate System");
                System.out.println("---------------------------------------");
                RealEstate user = new RealEstate();
                Admin a = new Admin();

                //user.register();
                do {
                    System.out.println("Please Enter your Email ID");
                    emailID = sc.next().trim();
                    flag = emailID.endsWith("@gmail.com");
                    for (AdminData ad : adminList) {
                        if (emailID.equals(ad.email)) {
                            Admin.connectAsAdmin();

                        }
                        break;
                    }
                    if (!flag) {
                        System.out.println("Invalid email ID");
                    }
                } while (!flag);
                System.out.println("1.Register\n2.login");
                int choice = sc.nextInt();


                switch (choice) {
                    case 1:
                        new RealEstate().register();
                        break;
                    case 2:
                        new RealEstate().login(emailID);
                        break;
                    default:
                        System.out.println("enter valid choice");
                }


            } catch (Exception e) {
                System.out.println("Unexpected error in system: " + e.getMessage());
            } finally {
                sc.close();
            }

        }
    }