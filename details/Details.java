package details;

import java.sql.*;
import java.util.*;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;

// ---------------- Model Class ----------------
class Details {
    int id;
    String name, address, area, facility, imgPath;
    double price;

    public Details(int id, String name, String address, double price, String area, String facility, String imgPath) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.price = price;
        this.area = area;
        this.facility = facility;
        this.imgPath = imgPath;
    }

    public String toString() {
        return "\nID: " + id + "\nName: " + name + "\nAddress: " + address + "\nPrice: " + price +
                "\nArea: " + area + "\nFacilities: " + facility + "\nImage Path: " + imgPath + "\n";
    }
}

// ---------------- DAO Interface ----------------
interface PropertyDAO {
    List<Details> searchProperty(String city, String type) throws Exception;
    Details getPropertyById(String city, int id) throws Exception;
    boolean deleteProperty(String city, int id) throws Exception;
    String getImagePath(String city, int id) throws Exception;
}

// ---------------- DAO Implementation ----------------
class PropertyDAOImpl implements PropertyDAO {

    Connection con;

    public PropertyDAOImpl() throws Exception {
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/realestate", "root", "yourpassword");
    }

    public List<Details> searchProperty(String city, String type) throws Exception {
        List<Details> list = new ArrayList<>();
        PreparedStatement pst = con.prepareStatement("SELECT * FROM " + city + " WHERE rName LIKE ?");
        pst.setString(1, type + "%");
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            list.add(new Details(
                    rs.getInt("rId"), rs.getString("rName"), rs.getString("rAddress"),
                    rs.getDouble("rPrice"), rs.getString("rArea"), rs.getString("rFacility"),
                    rs.getString("rPath")));
        }
        return list;
    }

    public Details getPropertyById(String city, int id) throws Exception {
        PreparedStatement pst = con.prepareStatement("SELECT * FROM " + city + " WHERE rId=?");
        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            return new Details(
                    rs.getInt("rId"), rs.getString("rName"), rs.getString("rAddress"),
                    rs.getDouble("rPrice"), rs.getString("rArea"), rs.getString("rFacility"),
                    rs.getString("rPath"));
        }
        return null;
    }

    public boolean deleteProperty(String city, int id) throws Exception {
        CallableStatement cst = con.prepareCall("{CALL deleteData (?,?)}");
        cst.setString(1, city);
        cst.setInt(2, id);
        return cst.executeUpdate() > 0;
    }

    public String getImagePath(String city, int id) throws Exception {
        PreparedStatement pst = con.prepareStatement("SELECT rPath FROM " + city + " WHERE rId=?");
        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) return rs.getString("rPath");
        return null;
    }
}

// ---------------- Service Layer ----------------
class PropertyService {

    Scanner sc = new Scanner(System.in);
    PropertyDAO dao;

    public PropertyService() throws Exception {
        dao = new PropertyDAOImpl();
    }

    public void buyProperty() throws Exception {
        System.out.print("Enter City: ");
        String city = sc.next().toLowerCase();

        System.out.print("Enter Property Type (flat/bungalow/row-house etc): ");
        String type = sc.next().toLowerCase();

        List<Details> list = dao.searchProperty(city, type);
        if (list.isEmpty()) {
            System.out.println("No Property Found!");
            return;
        }

        for (Details d : list) System.out.println(d);

        System.out.print("Enter Property ID to Purchase: ");
        int id = sc.nextInt();

        Details selected = dao.getPropertyById(city, id);
        if (selected == null) {
            System.out.println("Invalid ID.");
            return;
        }

        String img = dao.getImagePath(city, id);
        if (img != null && new File(img).exists()) Desktop.getDesktop().open(new File(img));

        if (dao.deleteProperty(city, id)) System.out.println("✅ Purchase Successful!");

        FileOutputStream fos = new FileOutputStream(city + "_PurchaseReceipt.txt");
        fos.write(selected.toString().getBytes());
        fos.close();
        System.out.println("📄 Receipt Saved.");
    }
}