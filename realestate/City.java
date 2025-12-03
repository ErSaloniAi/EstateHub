package realestate;
import Connection.*;
import dbms.*;
import java.io.*;
import java.sql.*;
import java.util.*;

import static realestate.City.con;


interface Properties {
    void residential() throws SQLException, IOException, Exception;
    void industrial() throws IOException, SQLException;
    void commercial() throws IOException, SQLException;
}
public abstract class City {
    public int cityNo;
    public String cityName;
    public int totalFlat;
    public int totalBunglow;
    public int totalTenement;
    public int totalRow_house;
    public int total_villa;
    public int total;
    static Connection con;



    static Surat s;
    static Ahmedabad a;
    static Vadodara v;
    static Rajkot r;
    static Bhavnagar b;

    public City(int cityNo, String cityName, int totalFlat, int totalBunglow, int totalTenement, int totalRow_house, int total_villa,int total) {
        this.cityNo = cityNo;
        this.cityName = cityName;
        this.totalFlat = totalFlat;
        this.totalBunglow = totalBunglow;
        this.totalTenement = totalTenement;
        this.totalRow_house = totalRow_house;
        this.total_villa = total_villa;
        this.total = total;
    }

    public static void main(String[] args) throws Exception {
        a = new Ahmedabad(1,"Ahmedabad",5,3,5,3,2,18);;
        r = new Rajkot(2,"Rajkot",3,2,4,2,2,13);
        s = new Surat(3,"surat",3,2,3,2,2,12);
        b = new Bhavnagar(4,"Bhavnagar",2,1,2,2,1,8);
        v = new Vadodara(5,"Vadodara",4,3,3,2,1,13);
        CreateConnection.connectDatabase();
        Property p = new Property();
//        try {
//            p.loadFromDatabase("Ahmedabad");
//        } catch (Exception e) {
//            throw new RuntimeException(e.getMessage());
//        }
//            new Property().City_Property(CreateConnection.con);
//        a.residential();
        a.commercial();
        a.industrial();
//        r.residential();
//        r.commercial();
//        r.industrial();
//        System.out.println(Ahmedabad.ha.isEmpty());
//       s.residential();
//       s.industrial();
//       s.commercial();
//        b.residential();
//        b.commercial();
//        b.industrial();
//        v.residential();
//        v.commercial();
//        v.industrial();
//        Collection c = Ahmedabad.ha.entrySet();
//        int i = 1;
//        System.out.println(Surat.hs.isEmpty());

//        while(i <= s.totalFlat) {
//            System.out.println(Surat.hs.isEmpty());
//            i++;
//        }
//        Collection c1 = Surat.hs.entrySet();
//        Iterator itr = c1.iterator();
//        while(itr.hasNext()){
//            System.out.println("enter");
//
//            System.out.println(itr.next().toString());
//        }
    }





}
class Instruction{
    public void instruction(){
        System.out.println("-------------Instructions---------------");System.out.println("Welcome to PropertyHub!");
        System.out.println("1. Login as Admin using your registered email.");
        System.out.println("2. Browse, buy, sell, or rent properties securely.");
        System.out.println("--------------------------------------------------");

    }
}
class Property extends CreateConnection{
    static LinkedList<City> cities = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);
    static PreparedStatement pst;
    public static void City_Property (Connection con) throws SQLException {
        cities.add(City.a);
        cities.add(City.s);
        cities.add(City.v);
        cities.add(City.r);
        cities.add(City.b);

        String sql = "INSERT INTO City1 VALUES (?, ?, ?, ?, ?,?,?,?)";
        pst = con.prepareStatement(sql);
        for (City c : cities) {
            pst.setInt(1, c.cityNo);
            pst.setString(2, c.cityName);
            pst.setInt(3, c.totalFlat);
            pst.setInt(4, c.totalBunglow);
            pst.setInt(5, c.totalTenement);
            pst.setInt(6,c.totalRow_house);
            pst.setInt(7,c.total_villa);
            pst.setInt(8,c.total);
            new Property();
            pst.executeUpdate();

        }
        //    Surat s = new Surat();

        System.out.println("All cities inserted successfully.");
    }
    public static void loadFromDatabase(String cityName) throws SQLException {
        // Sanitize cityName to avoid SQL injection
        String cleanCityName = cityName.toLowerCase();

        // Allow only specific city names
        List<String> allowedCities = Arrays.asList("ahmedabad", "bhavnagar", "surat", "vadodara", "rajkot");
        if (!allowedCities.contains(cleanCityName)) {
            System.out.println("City not found.");
            return;
        }

        // Build table name dynamically
        String tableName = cleanCityName ;

        // SQL with dynamic table name
        String sql = "SELECT rId, rName, rAddress, rPrice, rArea, rFacility, rPath,rImage FROM " + tableName;

        PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Details d = new Details(
                        rs.getInt("rId"),
                        rs.getString("rName"),
                        rs.getString("rAddress"),
                        rs.getString("rFacility"), rs.getString("rAddress"), rs.getDouble("rPrice"),
                        rs.getBlob("rImage"), rs.getString("rArea"),
                        rs.getString("rFacility")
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
        }
    }




// Subclasses
class Ahmedabad extends City implements Properties {

    // Scanner (unused now, but kept if you plan to take input later)
    static Scanner sc = new Scanner(System.in);
    static int id;
    // To store property details
    public static HashMap<String, Details> ha = new HashMap<>();

    // Constructor
    public Ahmedabad(int cityNo, String cityName, int totalFlat, int totalBungalow, int totalTenement,
                     int totalRow_house, int totalVilla, int total) {
        super(cityNo, cityName, totalFlat, totalBungalow, totalTenement, totalRow_house, totalVilla, total);
    }

    /**
     * -----------------------------
     * RESIDENTIAL PROPERTIES
     * -----------------------------
     */
    @Override
    public void residential() throws SQLException, IOException {

        String[] names = {
                "flat1", "flat2", "flat3", "flat4", "flat5",
                "bungalow1", "bungalow2", "bungalow3",
                "tenement1", "tenement2", "tenement3", "tenement4", "tenement5",
                "row-house1", "row-house2", "row-house3",
                "villa1", "villa2"
        };

        String[] areas = {
                "1200 sq ft", "1400 sq ft", "1000 sq ft", "1500 sq ft", "1100 sq ft",
                "2000 sq ft", "2200 sq ft", "2100 sq ft",
                "900 sq ft", "950 sq ft", "980 sq ft", "1000 sq ft", "1020 sq ft",
                "1600 sq ft", "1650 sq ft", "1700 sq ft",
                "2500 sq ft", "2400 sq ft"
        };

        String[] facilities = {
                "Parking, Water, Electricity", "Gym, Lift, 24x7 Water", "Electricity, Lift",
                "Water, Electricity(24*7)", "Parking, CCTV, Wifi",
                "Garden, Security", "Lift, CCTV, Water", "Security, Water, Wifi",
                "Electricity, Maintenance", "Parking, Gym", "Water, Wifi",
                "Lift, Security", "CCTV, Electricity",
                "Wi-Fi, Parking, 24x7 Electricity", "Playground, CCTV",
                "Security, Garden, Gym", "Swimming Pool, Gym, CCTV", "Wi-Fi, Garden, 24x7 Security"
        };

        String[] addresses = {
                "Near Stadium Road, Ahmedabad", "Near Naranpura Road, Ahmedabad",
                "Near Law Garden, Ahmedabad", "Near SG Highway, Ahmedabad",
                "Near Paldi, Ahmedabad", "Near Iscon Cross Road, Ahmedabad",
                "Near Maninagar, Ahmedabad", "Near Satellite Road, Ahmedabad",
                "Near Bodakdev, Ahmedabad", "Near Vastrapur, Ahmedabad",
                "Near Navrangpura, Ahmedabad", "Near Chandkheda, Ahmedabad",
                "Near Bopal, Ahmedabad", "Near Thaltej, Ahmedabad",
                "Near Prahladnagar, Ahmedabad", "Near Naroda, Ahmedabad",
                "Near Jivraj Park, Ahmedabad", "Near Shahibaug, Ahmedabad"
        };

        double[] prices = {
                4500000.0, 5200000.0, 3800000.0, 6000000.0, 4200000.0,
                12000000.0, 13500000.0, 12500000.0,
                2800000.0, 3000000.0, 3200000.0, 3500000.0, 3600000.0,
                7000000.0, 7200000.0, 7500000.0,
                16000000.0, 15500000.0
        };

        String[] ownerName = {
                "Harshadbhai Gorsiya", "Rajesh Patel", "Mehul Shah", "Sureshbhai Rana", "Kiran Joshi",
                "Rameshbhai Parmar", "Bhavesh Trivedi", "Vishal Desai", "Ankit Sharma", "Pankaj Mehta",
                "Nilesh Chauhan", "Amitbhai Solanki", "Chirag Bhatt", "Deepak Panchal", "Hiren Vyas",
                "Manoj Dave", "Arvindbhai Patel", "Sanjay Trivedi"
        };

        Long[] ownerContact = {
                9685421370L, 9876543210L, 9123456780L, 9012345678L, 9988776655L, 9090909090L,
                9321456789L, 9876501234L, 9400123456L, 9512345678L, 9877012345L, 9898989898L,
                9723456789L, 9345678901L, 9456123789L, 9234567890L, 9367890123L, 9876123450L
        };

        String[] ownerAddress = {
                "Nikol, Ahmedabad", "Maninagar, Ahmedabad", "Althan, Surat", "Karelibaug, Vadodara",
                "Ghatlodia, Ahmedabad", "Vesu, Surat", "Ellis Bridge, Ahmedabad", "Gotri, Vadodara",
                "Satellite, Ahmedabad", "Adajan, Surat", "Fategunj, Vadodara", "Paldi, Ahmedabad",
                "Navsari Road, Navsari", "Bopal, Ahmedabad", "Athwalines, Surat",
                "Waghodia Road, Vadodara", "Gandhinagar, Gujarat", "Naranpura, Ahmedabad"
        };
        try {
            dbms.insertProperties(CreateConnection.con,
                    "ahmedabad",       // cityName
                    "residential",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * -----------------------------
     * INDUSTRIAL PROPERTIES
     * -----------------------------
     */
    @Override
    public void industrial() throws IOException, SQLException {

        String[] names = {"Factory1", "Factory2", "Warehouse1", "Warehouse2", "ManufacturingUnit1",
                "ManufacturingUnit2", "Workshop1", "Workshop2"};

        String[] areas = {"15000 sq ft", "20000 sq ft", "12000 sq ft", "18000 sq ft",
                "25000 sq ft", "30000 sq ft", "8000 sq ft", "10000 sq ft"};

        String[] facilities = {
                "Power Supply, Water, Parking", "CCTV, Security, Power Backup",
                "Loading Dock, Parking, Water", "High Ceiling, Power Supply, Security",
                "Machinery Space, Parking, 24x7 Electricity", "Warehouse Shed, Security, Water Supply",
                "Workshop Tools, Maintenance Area", "Crane Facility, Parking, Security"
        };

        String[] addresses = {"Near Naroda GIDC, Ahmedabad", "Near Vatva GIDC, Ahmedabad",
                "Near Sachin GIDC, Surat", "Near Makarpura GIDC, Vadodara",
                "Near Vapi GIDC, Valsad", "Near Halol GIDC, Panchmahal",
                "Near Chhatral GIDC, Gandhinagar", "Near Sanand GIDC, Ahmedabad"};

        double[] prices = {35000000.0, 50000000.0, 25000000.0, 40000000.0, 60000000.0,
                75000000.0, 20000000.0, 30000000.0};

        String[] ownerName = {"Pareshbhai Patel", "Jitendra Shah", "Ashwinbhai Mehta", "Mahendra Desai",
                "Niranjan Joshi", "Vinodbhai Parmar", "Rajesh Chauhan", "Haresh Trivedi"};

        Long[] ownerContact = {9825111122L, 9898554321L, 9723987601L, 9876002301L, 9811234567L,
                9900087654L, 9321678001L, 9876554321L};

        String[] ownerAddress = {"Naroda, Ahmedabad", "Vatva, Ahmedabad", "Sachin, Surat", "Makarpura, Vadodara",
                "Vapi, Valsad", "Halol, Panchmahal", "Chhatral, Gandhinagar", "Sanand, Ahmedabad"};
        try {
            dbms.insertProperties(CreateConnection.con,
                    "ahmedabad",       // cityName
                    "industrial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * -----------------------------
     * COMMERCIAL PROPERTIES
     * -----------------------------
     */
    @Override
    public void commercial() throws IOException, SQLException {

        String[] names = {"mall1", "mall2", "shop1", "shop2",
                "showroom1", "showroom2", "office1", "office2"};

        String[] areas = {"800 sq ft", "1200 sq ft", "2500 sq ft", "3000 sq ft",
                "1000 sq ft", "1500 sq ft", "5000 sq ft", "8000 sq ft"};

        String[] facilities = {
                "Parking, Electricity, Water", "Parking, AC, CCTV",
                "Lift, Wi-Fi, Power Backup", "Conference Hall, Wi-Fi, Security",
                "Reception, Waiting Area, Parking", "Lift, AC, Power Backup",
                "Restaurant, Banquet Hall, Parking", "Swimming Pool, Security, Garden, Parking"
        };

        String[] addresses = {"Near CG Road, Ahmedabad", "Near Law Garden, Ahmedabad", "Near Ring Road, Surat",
                "Near Sayajigunj, Vadodara", "Near Shahibaug, Ahmedabad", "Near Sector 21, Gandhinagar",
                "Near Athwalines, Surat", "Near Alkapuri, Vadodara"};

        double[] prices = {8500000.0, 12000000.0, 18000000.0, 22000000.0, 9500000.0, 12500000.0,
                45000000.0, 60000000.0};

        String[] ownerName = {"Jignesh Shah", "Hardik Patel", "Sanjay Mehta", "Prakashbhai Desai",
                "Rohit Parmar", "Mitesh Joshi", "Vikasbhai Rana", "Chetan Trivedi"};

        Long[] ownerContact = {9825001122L, 9898765432L, 9723456701L, 9876543201L, 9811122233L,
                9900098765L, 9321678901L, 9876001234L};

        String[] ownerAddress = {"Ellis Bridge, Ahmedabad", "Satellite, Ahmedabad", "Athwa Gate, Surat",
                "Fateganj, Vadodara", "Thaltej, Ahmedabad", "Sector 19, Gandhinagar",
                "Nanpura, Surat", "Gotri Road, Vadodara"};

        try {
            dbms.insertProperties(CreateConnection.con,
                    "ahmedabad",       // cityName
                    "commercial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}



class Surat extends City implements Properties {
    static int id;

    Scanner sc = new Scanner(System.in);

    // HashMap to store property details
    static HashMap<String, Details> hs = new HashMap<>();

    // Constructor
    public Surat(int cityNo, String cityName, int totalFlat, int totalBunglow,
                 int totalTenement, int totalRow_house, int total_villa, int total) throws SQLException {
        super(cityNo, cityName, totalFlat, totalBunglow, totalTenement, totalRow_house, total_villa, total);
    }


    // Commercial not yet implemented
    @Override

    public void commercial() throws SQLException, IOException {
        String[] names = {
                "mall1", "mall2", "shop1", "shop2",
                "showroom1", "showroom2", "office1", "office2"
        };

        String[] areas = {
                "450 sq ft", "600 sq ft",
                "1200 sq ft", "1500 sq ft",
                "2500 sq ft", "3000 sq ft",
                "5000 sq ft", "8000 sq ft"
        };

        String[] facilities = {
                "Parking, CCTV", "Lift, Security",
                "WiFi, Conference Room", "AC, Power Backup",
                "Display Area, Parking", "Storage, Security",
                "Loading Dock, Security", "Large Storage, Parking"
        };

        String[] addresses = {
                "Ring Road, Surat", "Adajan, Surat",
                "Nanpura, Surat", "City Light, Surat",
                "Vesu, Surat", "Athwalines, Surat",
                "Palsana, Surat", "Kadodara, Surat"
        };

        double[] prices = {
                3500000.0, 4200000.0,
                8000000.0, 9500000.0,
                15000000.0, 17500000.0,
                20000000.0, 25000000.0
        };

        String[] ownerName = {
                "Rakeshbhai Patel",
                "Jayesh Shah",
                "Anil Desai",
                "Maheshbhai Rana",
                "Ketan Joshi",
                "Ramesh Trivedi",
                "Vinodbhai Parmar",
                "Sanjaybhai Mehta"
        };

        Long[] ownerContact = {
                9876543211L,
                9825012345L,
                9723456781L,
                9090901234L,
                9512345671L,
                9898981234L,
                9345678912L,
                9456123790L
        };

        String[] ownerAddress = {
                "Varachha, Surat",
                "Citylight, Surat",
                "Althan, Surat",
                "Parle Point, Surat",
                "Pal, Surat",
                "Ghod Dod Road, Surat",
                "Katargam, Surat",
                "Udhna, Surat"
        };
        try {
            dbms.insertProperties(CreateConnection.con,
                    "surat",       // cityName
                    "commercial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    // Residential Properties
    public void residential() throws SQLException, IOException {
        String[] names = {
                "flat1", "flat2", "flat3",
                "bungalow1", "bungalow2",
                "tenement1", "tenement2", "tenement3",
                "row-house1", "row-house2",
                "villa1", "villa2"
        };

        String[] areas = {
                "1050 sq ft", "1200 sq ft", "1350 sq ft",
                "2100 sq ft", "2200 sq ft",
                "850 sq ft", "900 sq ft", "950 sq ft",
                "1650 sq ft", "1700 sq ft",
                "2400 sq ft", "2550 sq ft"
        };

        String[] facilities = {
                "Lift, Electricity, Water", "Wi-Fi, CCTV", "Parking, Water, Gym",
                "Garden, Lift", "CCTV, Wifi, Maintenance",
                "Water, Security", "Electricity, Lift", "Wifi, Gym",
                "Parking, Garden", "Playground, Security",
                "WiFi, Garden, Gym", "Swimming Pool, Gym"
        };

        String[] addresses = {
                "Near Ghod Dod Road, Surat", "Near Vesu, Surat", "Near Adajan, Surat",
                "Near Pal, Surat", "Near VIP Road, Surat",
                "Near Piplod, Surat", "Near Citylight, Surat", "Near Bhimrad, Surat",
                "Near Dumas, Surat", "Near Udhna, Surat",
                "Near Palsana, Surat", "Near Sachin, Surat"
        };

        double[] prices = {
                4800000.0, 5500000.0, 3900000.0, 6100000.0, 4300000.0,
                11800000.0, 14000000.0, 12750000.0,
                3100000.0, 3650000.0, 7700000.0, 15000000.0
        };

        String[] ownerName = {
                "Maheshbhai Joshi",
                "Yogesh Patel",
                "Pravin Shah",
                "Jayeshbhai Rana",
                "Dinesh Solanki",
                "Paresh Parmar",
                "Hitesh Trivedi",
                "Prashant Desai",
                "Kunal Sharma",
                "Mayank Mehta",
                "Chetan Chauhan",
                "Jignesh Bhatt"
        };

        Long[] ownerContact = {
                9825012345L, 9898123456L, 9726012345L,
                9877011122L, 9898981234L, 9900123456L,
                9877654321L, 9123012345L, 9512349087L,
                9345012345L, 9734567890L, 9456789012L
        };

        String[] ownerAddress = {
                "Vastral, Ahmedabad", "Navrangpura, Ahmedabad", "Katargam, Surat",
                "Sayajigunj, Vadodara", "Motera, Ahmedabad", "Adalaj, Gandhinagar",
                "City Light, Surat", "Subhanpura, Vadodara", "Ranip, Ahmedabad",
                "Piplod, Surat", "Makarpura, Vadodara", "Chandkheda, Ahmedabad"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "Surat",       // cityName
                    "Residential",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    // Industrial Properties
    public void industrial() throws SQLException, IOException {
        String[] names = {
                "Factory1", "Factory2", "Warehouse1", "Warehouse2", "ManufacturingUnit1",
                "ManufacturingUnit2", "Workshop1", "Workshop2"};

        String[] areas = {
                "5000 sq ft", "7500 sq ft", "6500 sq ft",
                "10000 sq ft", "8500 sq ft",
                "7200 sq ft", "9300 sq ft", "12000 sq ft"
        };

        String[] facilities = {
                "Power Backup, Water, Parking",
                "CCTV, Security, Loading Dock",
                "Water, Electricity, Parking",
                "Fire Safety, Water, Power Backup",
                "Storage, Water, CCTV",
                "Workshop Area, Crane Facility",
                "Cold Storage, Power Backup",
                "Parking, WiFi, Security"
        };

        String[] addresses = {
                "Pandesara GIDC, Surat",
                "Sachin GIDC, Surat",
                "Katargam, Surat",
                "Hazira, Surat",
                "Ichhapore, Surat",
                "Udhna ustrial Zone, Surat",
                "Bardoli Road, Surat",
                "Palsana GIDC, Surat"
        };

        double[] prices = {
                25000000.0, 32000000.0, 28000000.0, 45000000.0,
                30000000.0, 27000000.0, 35000000.0, 50000000.0
        };

        String[] ownerName = {
                "Rakeshbhai Patel",
                "Kishorbhai Shah",
                "Anilbhai Desai",
                "Vinodbhai Rana",
                "Sanjay Joshi",
                "Manishbhai Parmar",
                "Ashokbhai Solanki",
                "Bharatbhai Trivedi"
        };

        Long[] ownerContact = {
                9825011111L, 9898222222L, 9726333333L,
                9877444444L, 9898555555L, 9900666666L,
                9877777777L, 9123888888L
        };

        String[] ownerAddress = {
                "Nanpura, Surat", "Vesu, Surat", "Adajan, Surat",
                "Hazira, Surat", "Athwa Lines, Surat",
                "Udhna, Surat", "Piplod, Surat", "Ring Road, Surat"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "surat",       // cityName
                    "industrial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}


class Vadodara extends City implements Properties {
    public Vadodara(int cityNo, String cityName, int totalFlat, int totalBunglow, int totalTenement, int totalRow_house, int total_villa, int total) {
        super(cityNo, cityName, totalFlat, totalBunglow, totalTenement, totalRow_house, total_villa, total);
    }

    static int id;

    static HashMap<String, Details> hv = new HashMap<>();

    // ---------- RESIDENTIAL ----------
    public void residential() throws SQLException, IOException {
        String[] names = {
                "flat1", "flat2", "flat3", "flat4",
                "bungalow1", "bungalow2", "bungalow3",
                "tenement1", "tenement2", "tenement3",
                "row-house1", "row-house2",
                "villa1"
        };

        String[] areas = {
                "1000 sq ft", "1050 sq ft", "1100 sq ft", "1200 sq ft",
                "2000 sq ft", "2100 sq ft", "2200 sq ft",
                "850 sq ft", "900 sq ft", "950 sq ft",
                "1600 sq ft", "1700 sq ft",
                "2400 sq ft"
        };

        String[] facilities = {
                "Lift, Water", "Electricity, Wifi", "Parking, Gym", "Water, Lift",
                "Garden, CCTV", "Water, Wifi", "Security, Maintenance",
                "Electricity, Lift", "Parking, CCTV", "Water, Wifi",
                "Garden, Gym", "CCTV, Water",
                "Swimming Pool, Gym"
        };

        String[] addresses = {
                "Near Alkapuri, Vadodara", "Near Gotri Road, Vadodara", "Near Karelibaug", "Near Manjalpur",
                "Near Vasna Road", "Near New Sama", "Near Gotri Sevasi",
                "Near Makarpura", "Near Tarsali", "Near Subhanpura",
                "Near Akota", "Near Gorwa",
                "Near Waghodia Road"
        };

        double[] prices = {
                4600000.0, 5100000.0, 3950000.0, 6250000.0, 4150000.0,
                11950000.0, 13800000.0, 12600000.0,
                2950000.0, 3450000.0, 7400000.0, 15200000.0, 15800000.0
        };

        String[] ownerName = {
                "Kishorbhai Patel", "Ashokbhai Shah", "Harshil Desai", "Vipul Rana",
                "Rohit Joshi", "Ghanshyam Parmar", "Tushar Trivedi",
                "Manishbhai Dave", "Hemant Chauhan", "Vivek Mehta",
                "Sagar Panchal", "Nirav Bhatt", "Jatin Vyas"
        };

        Long[] ownerContact = {
                9823456789L, 9723987654L, 9876012345L,
                9345678123L, 9812345670L, 9890123456L,
                9723012345L, 9098123456L, 9512789012L,
                9367012345L, 9876541098L, 9123567890L,
                9456789345L
        };

        String[] ownerAddress = {
                "Isanpur, Ahmedabad", "Ambawadi, Ahmedabad", "Varachha, Surat",
                "Akota, Vadodara", "Shahibaug, Ahmedabad", "Sector 21, Gandhinagar",
                "Parle Point, Surat", "Old Padra Road, Vadodara", "Gomtipur, Ahmedabad",
                "Athwa Gate, Surat", "Manjalpur, Vadodara", "Thaltej, Ahmedabad",
                "Kalol, Gandhinagar"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "vadodara",       // cityName
                    "Residential",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ---------- COMMERCIAL ----------
    public void commercial() throws SQLException, IOException {
        String[] names = {"shop1", "shop2", "showroom1", "office1", "office2", "mall1", "mall2"};

        String[] areas = {"500 sq ft", "600 sq ft", "550 sq ft", "1500 sq ft", "1800 sq ft", "10000 sq ft", "12000 sq ft"};

        String[] facilities = {"Electricity, Parking", "Water, CCTV", "Wifi, Parking", "AC, Lift", "Conference Hall, Wifi", "Food Court, Parking", "Theatre, Escalator"};

        String[] addresses = {"Near Alkapuri Main Road", "Gotri Road", "Karelibaug Circle", "Manjalpur Cross Road", "Fategunj, Vadodara", "Sevasi Road", "Near Race Course"};

        double[] prices = {2500000.0, 2800000.0, 3000000.0, 7500000.0, 8200000.0, 25000000.0, 28000000.0};

        String[] ownerName = {"Mitesh Patel", "Sanjay Shah", "Rohit Sharma", "Rajesh Mehta", "Kunal Joshi", "Mahesh Parmar", "Chetan Trivedi"};

        Long[] ownerContact = {9876001111L, 9898002222L, 9723003333L, 9345004444L, 9512005555L, 9729006666L, 9897007777L};

        String[] ownerAddress = {"Alkapuri, Vadodara", "Ellis Bridge, Ahmedabad", "Nanpura, Surat", "Gotri, Vadodara", "Satellite, Ahmedabad", "Athwalines, Surat", "Vesu, Surat"};

        try {
            dbms.insertProperties(CreateConnection.con,
                    "vadodara",       // cityName
                    "commercial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ---------- INDUSTRIAL ----------
    public void industrial() throws SQLException, IOException {
        String[] names = {"Factory1", "Factory2", "Warehouse2", "ManufacturingUnit1",
                "ManufacturingUnit2", "Workshop1"};

        String[] areas = {"15000 sq ft", "18000 sq ft", "20000 sq ft", "22000 sq ft", "30000 sq ft", "35000 sq ft"};

        String[] facilities = {"Power Supply, Parking", "Water Supply, Security", "Loading Dock, Parking", "CCTV, Storage", "High Power Electricity, Borewell", "Railway Connectivity, Parking"};

        String[] addresses = {"Makarpura GIDC", "Nandesari GIDC", "Por Industrial Area", "Samlaya GIDC", "Padra Industrial Zone", "Manjusar GIDC"};

        double[] prices = {45000000.0, 52000000.0, 60000000.0, 68000000.0, 85000000.0, 92000000.0};

        String[] ownerName = {"Pravin Patel", "Kailash Shah", "Naresh Desai", "Vinod Rana", "Arun Joshi", "Bharat Parmar"};

        Long[] ownerContact = {9728008888L, 9876009999L, 9345011111L, 9512022222L, 9897033333L, 9729044444L};

        String[] ownerAddress = {"Vadodara City", "Gotri, Vadodara", "Nandesari", "Akota, Vadodara", "Makarpura, Vadodara", "Por, Vadodara"};

        try {
            dbms.insertProperties(CreateConnection.con,
                    "vadodara",       // cityName
                    "industrial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

class Rajkot extends City implements Properties {
    public Rajkot(int cityNo, String cityName, int totalFlat, int totalBunglow, int totalTenement, int totalRow_house, int total_villa, int total) {
        super(cityNo, cityName, totalFlat, totalBunglow, totalTenement, totalRow_house, total_villa, total);
    }

    static HashMap<String, Details> hr = new HashMap<>();

    // ---------------- RESIDENTIAL ----------------
    public void residential() throws IOException, SQLException {
        String[] names = {
                "flat1", "flat2", "flat3",
                "bungalow1", "bungalow2",
                "tenement1", "tenement2", "tenement3", "tenement4",
                "row-house1", "row-house2",
                "villa1", "villa2"
        };

        String[] areas = {
                "1000 sq ft", "1100 sq ft", "1200 sq ft",
                "2000 sq ft", "2100 sq ft",
                "800 sq ft", "850 sq ft", "900 sq ft", "950 sq ft",
                "1600 sq ft", "1700 sq ft",
                "2400 sq ft", "2500 sq ft"
        };

        String[] facilities = {
                "Parking, Water, Electricity", "Lift, Security", "WiFi, Electricity",
                "Garden, CCTV", "Lift, Water",
                "Water, Maintenance", "Electricity, Parking", "Wifi, CCTV", "Security, Water",
                "Playground, Gym", "Parking, Garden",
                "WiFi, Gym, CCTV", "Garden, Lift"
        };

        String[] addresses = {
                "Near Limda Chowk, Rajkot", "Near Yagnik Road, Rajkot", "Near Race Course, Rajkot",
                "Near Kalawad Road", "Near Ring Road",
                "Near University Road", "Near Raiya Road", "Near Nana Mava", "Near Mavdi Road",
                "Near Kothariya", "Near Greenland Chowk",
                "Near Airport Road", "Near Ghanteshwar"
        };

        double[] prices = {
                4700000.0, 5300000.0, 4000000.0, 6400000.0, 4350000.0,
                12100000.0, 14200000.0, 12900000.0,
                3050000.0, 3550000.0, 7600000.0, 15400000.0, 16200000.0
        };

        String[] ownerName = {
                "Rakeshbhai Patel", "Sunil Shah", "Piyush Desai",
                "Dharmesh Rana", "Jagdish Joshi", "Chandrakant Parmar",
                "Naresh Trivedi", "Harsh Dave", "Vimal Chauhan",
                "Rajnish Mehta", "Kalpesh Panchal", "Anil Bhatt", "Yatin Vyas"
        };

        Long[] ownerContact = {
                9824789012L, 9734567812L, 9876098765L, 9345612345L, 9812309876L,
                9890112233L, 9723987612L, 9098321456L, 9512765432L, 9367890321L,
                9876509876L, 9123654321L, 9456701234L
        };

        String[] ownerAddress = {
                "Naroda, Ahmedabad", "CG Road, Ahmedabad", "Sarthana, Surat",
                "Gotri Road, Vadodara", "Ashram Road, Ahmedabad", "Sector 11, Gandhinagar",
                "Piplod Canal Road, Surat", "Ajwa Road, Vadodara", "Odhav, Ahmedabad",
                "Nanpura, Surat", "Karelibaug Extension, Vadodara", "Bodakdev, Ahmedabad",
                "Chhatral, Gandhinagar"
        };


        try {
            dbms.insertProperties(CreateConnection.con,
                    "rajkot",       // cityName
                    "Residential",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ---------------- INDUSTRIAL ----------------
    public void industrial() throws IOException, SQLException {
        String[] names = {"Factory1", "Factory2", "Warehouse1", "ManufacturingUnit1",
                "ManufacturingUnit2", "Workshop1"};

        String[] areas = {
                "15000 sq ft", "20000 sq ft", "25000 sq ft", "18000 sq ft",
                "12000 sq ft", "22000 sq ft"
        };

        String[] facilities = {
                "3-Phase Power, Parking", "CCTV, Security, Power Backup",
                "Loading Dock, Water Supply", "Security, Electricity",
                "Parking, Borewell Water", "WiFi, Power Backup, Security"
        };

        String[] addresses = {
                "Aji Industrial Area, Rajkot", "Gondal Road GIDC, Rajkot",
                "Shapar-Veraval GIDC", "Metoda GIDC, Rajkot",
                "Gondal Highway Industrial Zone", "Lodhika GIDC"
        };

        double[] prices = {
                30000000.0, 45000000.0, 60000000.0, 38000000.0, 25000000.0, 47000000.0
        };

        String[] ownerName = {
                "Dineshbhai Patel", "Prakash Shah", "Rohit Desai",
                "Bharat Rana", "Mahesh Joshi", "Sanjay Parmar"
        };

        Long[] ownerContact = {
                9825012345L, 9876091234L, 9734512345L,
                9898765432L, 9123450987L, 9345612340L
        };

        String[] ownerAddress = {
                "Aji, Rajkot", "Kalavad Road, Rajkot", "Varachha, Surat",
                "Alkapuri, Vadodara", "Sector 21, Gandhinagar", "Piplod, Surat"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "rajkot",       // cityName
                    "industrial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ---------------- COMMERCIAL ----------------
    public void commercial() throws IOException, SQLException {
        String[] names = {
                "Office1", "Office2", "Shop1", "Shop2", "mall1", "showroom1"
        };

        String[] areas = {
                "2000 sq ft", "2500 sq ft", "800 sq ft", "1000 sq ft",
                "5000 sq ft", "7000 sq ft"
        };

        String[] facilities = {
                "Lift, Parking, WiFi", "Security, Electricity, AC",
                "Parking, Water", "WiFi, CCTV",
                "Escalator, Parking, Fire Safety", "Lift, Generator Backup, Security"
        };

        String[] addresses = {
                "Near Race Course, Rajkot", "Kalavad Road, Rajkot",
                "Limda Chowk, Rajkot", "Trikon Baug, Rajkot",
                "Crystal Mall, Rajkot", "Imperial Heights, Rajkot"
        };

        double[] prices = {
                9000000.0, 12000000.0, 4500000.0, 5000000.0, 25000000.0, 32000000.0
        };

        String[] ownerName = {
                "Ashokbhai Mehta", "Mitesh Shah", "Rajeshbhai Chauhan",
                "Sureshbhai Patel", "Pravin Vyas", "Jignesh Trivedi"
        };

        Long[] ownerContact = {
                9824001122L, 9876509870L, 9723456780L,
                9345098765L, 9812345670L, 9367812345L
        };

        String[] ownerAddress = {
                "Kalupur, Ahmedabad", "Majura Gate, Surat", "Alkapuri, Vadodara",
                "Manjalpur, Vadodara", "Sector 19, Gandhinagar", "Adajan, Surat"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "rajkot",       // cityName
                    "commercial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}



class Bhavnagar extends City implements Properties {

    public Bhavnagar(int cityNo, String cityName, int totalFlat, int totalBunglow,
                     int totalTenement, int totalRow_house, int total_villa, int total) {
        super(cityNo, cityName, totalFlat, totalBunglow, totalTenement, totalRow_house, total_villa, total);
    }

    static HashMap<String, Details> hb = new HashMap<>();

    // ✅ Residential Properties
    public void residential() throws Exception {
        String[] names = {
                "flat1", "flat2",
                "bungalow1",
                "tenement1", "tenement2",
                "row-house1", "row-house2",
                "villa1"
        };

        String[] areas = {
                "950 sq ft", "1100 sq ft",
                "2000 sq ft",
                "850 sq ft", "900 sq ft",
                "1600 sq ft", "1650 sq ft",
                "2400 sq ft"
        };

        String[] facilities = {
                "Water, Lift", "Electricity, Wifi",
                "Garden, Water",
                "Security, Water", "Wifi, CCTV",
                "Parking, Playground", "CCTV, Garden",
                "Gym, Garden, Water"
        };

        String[] addresses = {
                "Near Panwadi, Bhavnagar", "Near Ghogha Circle, Bhavnagar",
                "Near Takhteshwar, Bhavnagar",
                "Near Bhavnagar University", "Near Nari Road",
                "Near Airport Road", "Near Kaliyabid",
                "Near Botad Highway"
        };

        double[] prices = {
                4900000.0, 5450000.0, 4100000.0, 6500000.0,
                4400000.0, 12300000.0, 13000000.0, 16500000.0
        };

        String[] ownerName = {
                "Bharatbhai Patel", "Pramod Shah",
                "Suresh Desai", "Kishan Rana",
                "Mukesh Joshi", "Ghanshyambhai Mehta",
                "Rajubhai Parmar", "Ashwin Trivedi"
        };

        Long[] ownerContact = {
                9824901234L, 9734123456L,
                9876345678L, 9345890123L,
                9812456789L, 9890223344L,
                9723567890L, 9098456123L
        };

        String[] ownerAddress = {
                "Gomtipur, Ahmedabad", "Shyamal, Ahmedabad",
                "Udhna, Surat", "Atladara, Vadodara",
                "Chandlodiya, Ahmedabad", "Sector 19, Gandhinagar",
                "Ring Road, Surat", "Alkapuri, Vadodara"
        };

        dbms.insertProperties(CreateConnection.con,
                "Bhavnagar",       // cityName
                "Residential",     // propertyType
                names, areas, facilities, addresses,
                prices, ownerName, ownerContact, ownerAddress);

    }

    // ✅ Commercial Properties
    public void commercial() throws SQLException, IOException {
        String[] names = {"shop1", "showroom1", "office1", "mall1"};
        String[] areas = {"450 sq ft", "600 sq ft", "1200 sq ft", "1500 sq ft"};
        String[] facilities = {"Water, Security", "CCTV, Wifi", "Parking, Lift", "Security, Wifi"};
        String[] addresses = {
                "Waghawadi Road, Bhavnagar",
                "Ghoghagate, Bhavnagar",
                "Near Court Road, Bhavnagar",
                "Nilambaug, Bhavnagar"
        };
        double[] prices = {2500000.0, 3200000.0, 8500000.0, 9200000.0};
        String[] ownerName = {"Nirav Mehta", "Chintan Patel", "Arun Desai", "Ravi Shah"};
        Long[] ownerContact = {9823456789L, 9712345678L, 9876501234L, 9321456780L};
        String[] ownerAddress = {
                "Kalupur, Ahmedabad",
                "Vesu, Surat",
                "Alkapuri, Vadodara",
                "Sector 21, Gandhinagar"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "Bhavnagar",       // cityName
                    "commercial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    // ✅ Industrial Properties
    public void industrial() throws SQLException, IOException {
        String[] names = {"Factory1", "Warehouse1", "ManufacturingUnit1", "Workshop2"};
        String[] areas = {"10000 sq ft", "15000 sq ft", "20000 sq ft", "25000 sq ft"};
        String[] facilities = {"Electricity, Water", "Security, Parking", "Loading Dock, CCTV", "Power Backup, Water"};
        String[] addresses = {
                "Nari Industrial Area, Bhavnagar",
                "Chitra GIDC, Bhavnagar",
                "Vora Bazar, Bhavnagar",
                "Budhel Industrial Zone, Bhavnagar"
        };
        double[] prices = {25000000.0, 35000000.0, 45000000.0, 60000000.0};
        String[] ownerName = {"Maheshbhai Patel", "Anilbhai Rana", "Vikram Shah", "Rajeshbhai Joshi"};
        Long[] ownerContact = {9812345678L, 9922334455L, 9723456780L, 9345678901L};
        String[] ownerAddress = {
                "Naroda, Ahmedabad",
                "Sachin GIDC, Surat",
                "Makarpura, Vadodara",
                "Kalol, Gandhinagar"
        };

        try {
            dbms.insertProperties(CreateConnection.con,
                    "Bhavnagar",       // cityName
                    "industrial",     // propertyType
                    names, areas, facilities, addresses,
                    prices, ownerName, ownerContact, ownerAddress);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

