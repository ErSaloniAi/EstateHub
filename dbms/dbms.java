package dbms;
import realestate.*;
import Connection.*;
//import
import java.io.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class dbms extends CreateConnection {
    public static double price;
    public static int id;
    public static File f1;
    public static File f;

    static Details d;
    static HashMap<String, Details> ha = new HashMap<>();

    public static void Sales_Data(String cityName, String propertyName) throws SQLException, IOException {


        if (cityName == null || cityName.isEmpty()) {
            throw new IllegalArgumentException("City name cannot be null or empty");
        }

        Scanner sc = new Scanner(System.in);

        // Map city name to table
        String tableName;
        switch (cityName.toLowerCase()) {
            case "ahmedabad":
                tableName = "ahmedabad";
                break;
            case "rajkot":
                tableName = "rajkot";
                break;
            case "surat":
                tableName = "surat";
                break;
            case "vadodara":
                tableName = "vadodara";
                break;
            case "bhavnagar":
                tableName = "bhavnagar";
                break;
            default:
                System.out.println("Invalid city name.");
                con.close();
                return;
        }

        // 1st query: Search property
        String sql = "SELECT rId, rName, rAddress, rPrice, rArea, rFacility, rPath " +
                "FROM " + tableName + " WHERE rName LIKE ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, propertyName + "%");
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            d = new Details(
                    rs.getInt("rId"),
                    rs.getString("rName"),
                    rs.getString("rAddress"),
                    rs.getDouble("rPrice"),
                    rs.getString("rArea"),
                    rs.getString("rFacility"),
                    rs.getString("rPath") // keep for later
            );

            System.out.println(
                    "ID: " + rs.getInt("rId") + "\t" +
                            "Name: " + rs.getString("rName") + "\t" +
                            "Address: " + rs.getString("rAddress") + "\t" +
                            "Price: " + rs.getDouble("rPrice") + "\t" +
                            "Area: " + rs.getString("rArea") + "\t" +
                            "Facility: " + rs.getString("rFacility") + "\t" +
                            "Path: " + rs.getString("rPath")
            );
        }

        System.out.println("Enter rId of the property you want to buy:");
        int i = sc.nextInt();

        System.out.println("Your selected property photo is being downloaded...");
        dbms.downloadPropertyImage(tableName, d.getId(), cityName);


        // Check property type restriction before deleting
        String typeCheckSQL = "SELECT rName FROM " + tableName + " WHERE rId = ?";
        PreparedStatement typePst = con.prepareStatement(typeCheckSQL);
        typePst.setInt(1, i);
        ResultSet typeRs1 = typePst.executeQuery();

        if (typeRs1.next()) {
            String actualType = typeRs1.getString("rName");
            if (!actualType.toLowerCase().startsWith(propertyName.toLowerCase())) {
                System.out.println("NOTE: The selected property ID (" + i +
                        ") is not a " + propertyName + " type. It is actually '" + actualType + "'.");
                con.close();
                return;
            }
        } else {
            System.out.println("No property found with the given ID.");
            con.close();
            return;
        }
        ha.put(propertyName, d);

        // 2nd query: Get chosen property details
        String sql1 = "SELECT rId, rName, rAddress, rPrice, rArea, rFacility, rPath " +
                "FROM " + tableName + " WHERE rId = ?";
        PreparedStatement pst1 = con.prepareStatement(sql1);
        pst1.setInt(1, i);
        ResultSet rs1 = pst1.executeQuery();

        while (rs1.next()) {
            price = rs1.getDouble("rPrice");
            id = rs1.getInt("rId");
            System.out.println(
                    "ID: " + rs1.getInt("rId") + "\t" +
                            "Name: " + rs1.getString("rName") + "\t" +
                            "Address: " + rs1.getString("rAddress") + "\t" +
                            "Price: " + rs1.getDouble("rPrice") + "\t" +
                            "Area: " + rs1.getString("rArea") + "\t" +
                            "Facility: " + rs1.getString("rFacility") + "\t" +
                            "Path: " + rs1.getString("rPath")
            );
        }

        // Delete procedure (purchase confirmation)
        String sql2 = "{call deleteData (?,?)}";
        CallableStatement cst = con.prepareCall(sql2);
        cst.setString(1, cityName);
        cst.setInt(2, i);
        int r = cst.executeUpdate();
        if (r > 0) System.out.println("Property purchased successfully.");
        else System.out.println("Property purchase failed.");

        // Save details into a text file
        File f = new File(cityName + "_PurchaseFile.txt");
        f.createNewFile();

        try (FileOutputStream fos = new FileOutputStream(f)) {
            String header = String.format(
                    "%-15s %-5s %-15s %-35s %-30s %-45s %-12s%n",
                    "Property", "ID", "Area", "Image Path", "Facilities", "Address", "Price"
            );
            fos.write(header.getBytes());
            fos.write("-------------------------------------------------------------------------------------------------------------\n".getBytes());

            Iterator<Map.Entry<String, Details>> itr = ha.entrySet().iterator();
            while (itr.hasNext()) {
                Map.Entry<String, Details> entry = itr.next();
                Details d = entry.getValue();

                String line = String.format(
                        "%-15s %-5d %-15s %-35s %-30s %-45s %-12.2f%n",
                        entry.getKey(),
                        d.getId(),
                        d.getArea(),
                        d.getPath(),
                        d.getFacility(),
                        d.getAddress(),
                        d.getPrice()
                );
                fos.write(line.getBytes());
            }
//            Customer.customer_details();
        }

        // Close resources
        rs.close();
        pst.close();
        rs1.close();
        pst1.close();
        typeRs1.close();
        typePst.close();
        cst.close();
        con.close();
    }
//   import java.sql.*;

    public static void downloadPropertyImage(String tableName, int propertyId, String cityName) {
        String photoSQL = "SELECT rPath FROM " + tableName + " WHERE rId = ?";

        try (PreparedStatement photoPst = con.prepareStatement(photoSQL)) {
            photoPst.setInt(1, propertyId);
            ResultSet photoRs = photoPst.executeQuery();

            if (photoRs.next()) {
                try {
                    // Case 1: Stored as file path (VARCHAR)
                    String path = photoRs.getString("rPath");
                    if (path != null && !path.trim().isEmpty()) {
                        System.out.println("Photo path stored in DB: " + path);
                        // You could open the file if it exists locally:
                        File file = new File(path);
                        if (file.exists()) {
                            System.out.println("Opening image from path...");
                            java.awt.Desktop.getDesktop().open(file);
                        } else {
                            System.out.println("File does not exist at given path: " + path);
                        }
                        return; // Exit since it's a path
                    }
                } catch (Exception e) {
                    // Ignored: if not VARCHAR, then fallback to BLOB
                }

                // Case 2: Stored as BLOB (binary image)
                Blob blob = photoRs.getBlob("rPath");
                if (blob != null) {
                    String fileName = cityName + "_property_" + propertyId + ".jpg";
                    try (InputStream is = blob.getBinaryStream();
                         FileOutputStream fos = new FileOutputStream(fileName)) {

                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = is.read(buffer)) != -1) {
                            fos.write(buffer, 0, bytesRead);
                        }
                        System.out.println("Image saved as: " + fileName);

                        // Optionally open the file after saving
                        File savedFile = new File(fileName);
                        java.awt.Desktop.getDesktop().open(savedFile);
                    }
                } else {
                    System.out.println("No image found for property ID " + propertyId);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void LowestPriceDynamicFetcher() throws SQLException {
        connectDatabase();

        CallableStatement cs = con.prepareCall("{CALL cheapestProperty()}");
        ResultSet rs = cs.executeQuery();

        System.out.println("\nCheapest Properties by City:");
        System.out.println("City\t\tID\tName\t\tPrice");
        System.out.println("-------------------------------------------");

        boolean found = false;
        while (rs.next()) {
            found = true;
            String city = rs.getString("City");
            int id = rs.getInt("rId");
            String name = rs.getString("rName");
            double price = rs.getDouble("rPrice");

            System.out.printf("%-10s\t%d\t%-15s\t%.2f\n", city, id, name, price);
        }

        if (!found) {
            System.out.println("No data found in any city tables!");
        }

        rs.close();
        cs.close();

    }

    public static void SearchPropertiesByBudgetCaller() throws SQLException {
        Scanner sc = new Scanner(System.in);
        String cityName = "";

        // Take input from user
        System.out.print("choose city name \n1.ahmedabad\n2. surat\n3. rajkot\n4. vadodara\n5. bhavnagar\n ");
        int cn = sc.nextInt();
        switch (cn) {
            case 1:
                cityName = "ahmedabad";
                break;
            case 2:
                cityName = "surat";
                break;
            case 3:
                cityName = "rajkot";
                break;
            case 4:
                cityName = "vadodara";
                break;
            case 5:
                cityName = "bhavnagar";
                break;
            default:
                break;
        }

        System.out.print("Enter maximum price: ");
        BigDecimal maxPrice = sc.nextBigDecimal();

        // DB connection details
        // CallableStatement for stored procedure
        CallableStatement cs = con.prepareCall("{CALL SearchPropertiesByBudget(?, ?)}");
        cs.setString(1, cityName);
        cs.setBigDecimal(2, maxPrice);

        ResultSet rs = cs.executeQuery();

        System.out.println("\nProperties in " + cityName + " under price " + maxPrice);
        System.out.println("ID\tName\t\tAddress\t\tPrice");
        System.out.println("-------------------------------------------------------------");

        boolean found = false;
        while (rs.next()) {
            found = true;
            int rId = rs.getInt("rId");
            String rName = rs.getString("rName");
            String rAddress = rs.getString("rAddress");
            double price = rs.getDouble("rPrice");

            System.out.printf("%d\t%-12s %-15s %.2f%n", rId, rName, rAddress, price);
        }

        if (!found) {
            System.out.println("No properties found in " + cityName + " under " + maxPrice);
        }

        rs.close();
        cs.close();


        sc.close();
    }


    public static void ShowAllPropertiesPricesCaller() throws SQLException {
        // Database connection details

        // Callable statement to call the procedure
        CallableStatement cs = con.prepareCall("{CALL ShowAllPropertiesPrices()}");

        // Execute the procedure
        boolean hasResult = cs.execute();

        // Process all result sets returned by the cursor loop
        while (hasResult) {
            ResultSet rs = cs.getResultSet();

            while (rs.next()) {
                // Since your procedure returns only "PropertyDetails" column
                String details = rs.getString("PropertyDetails");
                System.out.println(details);
            }

            rs.close();
            hasResult = cs.getMoreResults(); // Move to next result set (each FETCH returns one result set)
        }

        cs.close();
    }

    public static void countPropertiesByCity() throws SQLException {

        // city chosen from Customer class
        String city = Customer.chooseCity();
        CallableStatement cs = con.prepareCall("{CALL CountPropertiesByCity(?)}");
        cs.setString(1, city);

        ResultSet rs = cs.executeQuery();
        if (rs.next()) {
            System.out.println("Total Properties in " + city + " : " + rs.getInt("total"));
        }


        // Close resources
        rs.close();
        cs.close();
    }

    public static void getContacts() throws SQLException {
        Scanner sc = new Scanner(System.in);
        String sql = "select GetCustomerContact(?) as contact";
        PreparedStatement pst = con.prepareStatement(sql);

        // city chosen from Customer class
        String city = Customer.chooseCity();
        System.out.println("enter property id:");
        int custId = sc.nextInt();
        pst.setInt(1, custId);

        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            System.out.println("Contact of customer Id: " + custId + " : " + rs.getLong("contact"));
        }

        // Close resources
        rs.close();
        pst.close();
    }

    public static void insertProperties(Connection con, String cityName, String propertyType,
                                        String[] names, String[] areas, String[] facilities,
                                        String[] addresses, double[] prices,
                                        String[] ownerName, Long[] ownerContact,
                                        String[] ownerAddress) throws Exception {

        // Build dynamic table name (example: residential_bhavnagar, commercial_surat, etc.)
        String tableName = cityName.toLowerCase();

        // SQL without rId (auto-increment handled by DB)
        String sql = "INSERT INTO " + tableName +
                " (rName, rArea, rPath, rExtention, rFacility, rImage, rAddress, rPrice, OwnerName, OContact, OAddress) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pst = con.prepareStatement(sql);

        for (int i = 0; i < names.length; i++) {
            File imageFile = null;
            if (cityName.equalsIgnoreCase("ahmedabad") && propertyType.equalsIgnoreCase("residential")) {
                imageFile = new File("C:\\resident1 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("ahmedabad") && propertyType.equalsIgnoreCase("commercial")) {
                imageFile = new File("C:\\commercial1 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("ahmedabad") && propertyType.equalsIgnoreCase("industrial")) {
                imageFile = new File("C:\\industrial1 (" + (i + 1) + ").jpg");
            }
            if (cityName.equalsIgnoreCase("rajkot") && propertyType.equalsIgnoreCase("residential")) {
                imageFile = new File("C:\\resident2 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("rajkot") && propertyType.equalsIgnoreCase("commercial")) {
                imageFile = new File("C:\\commercial2 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("rajkot") && propertyType.equalsIgnoreCase("industrial")) {
                imageFile = new File("C:\\industrial2 (" + (i + 1) + ").jpg");
            }
            if (cityName.equalsIgnoreCase("vadodara") && propertyType.equalsIgnoreCase("residential")) {
                imageFile = new File("C:\\resident3 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("vadodara") && propertyType.equalsIgnoreCase("commercial")) {
                imageFile = new File("C:\\commercial3 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("vadodara") && propertyType.equalsIgnoreCase("industrial")) {
                imageFile = new File("C:\\industrial3 (" + (i + 1) + ").jpg");
            }
            if (cityName.equalsIgnoreCase("surat") && propertyType.equalsIgnoreCase("residential")) {
                imageFile = new File("C:\\resident4 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("surat") && propertyType.equalsIgnoreCase("commercial")) {
                imageFile = new File("C:\\commercial4 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("surat") && propertyType.equalsIgnoreCase("industrial")) {
                imageFile = new File("C:\\industrial3 (" + (i + 1) + ").jpg");
            }
            if (cityName.equalsIgnoreCase("bhavnagar") && propertyType.equalsIgnoreCase("residential")) {
                imageFile = new File("C:\\resident (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("bhavnagar") && propertyType.equalsIgnoreCase("commercial")) {
                imageFile = new File("C:\\commercial5 (" + (i + 1) + ").jpg");
            } else if (cityName.equalsIgnoreCase("bhavnagar") && propertyType.equalsIgnoreCase("industrial")) {
                imageFile = new File("C:\\industrial5 (" + (i + 1) + ").jpg");
            }

            if (!imageFile.exists()) {
                System.out.println("File not found: " + imageFile.getAbsolutePath());
                continue;
            }
            FileInputStream imageStream = new FileInputStream(imageFile);

            // Set parameters (shifted since rId is removed)
            pst.setString(1, names[i]);
            pst.setString(2, areas[i]);
            pst.setString(3, imageFile.getAbsolutePath());
            pst.setString(4, ".jpg");
            pst.setString(5, facilities[i]);
            pst.setBlob(6, imageStream);
            pst.setString(7, addresses[i]);
            pst.setDouble(8, prices[i]);
            pst.setString(9, ownerName[i]);
            pst.setLong(10, ownerContact[i]);
            pst.setString(11, ownerAddress[i]);

            // Save details in map (if you still need it)
            Details d = new Details(1, areas[i], imageFile.getAbsolutePath(),
                    facilities[i], addresses[i], prices[i], imageStream,
                    ownerName[i], ownerContact[i], ownerAddress[i]);

            int rowsInserted = pst.executeUpdate();
            imageStream.close();

            if (rowsInserted > 0) {
                System.out.println("Record inserted successfully into " + tableName + "!");
            } else {
                System.out.println("Insert failed for record in " + tableName);
            }
        }

        pst.close();
    }
}


