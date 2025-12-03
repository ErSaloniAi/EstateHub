package realestate;

import java.io.FileInputStream;
import java.sql.Blob;

public class Details {
    int id;
    String name;
    String address;
    double price;
    String area;
    String facility;
    String path;

    public Details(int id, String name, String address, double price, String area, String facility, String path) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.price = price;
        this.area = area;
        this.facility = facility;
        this.path = path;
    }

     public Details(int id, String name, String absolutePath, String s, String area, double v, FileInputStream imageStream) {
     }

     public Details(int rId, String rName, String rAddress, String facility, String address, double rPrice, FileInputStream imageStream, String rArea, Long aLong, String rFacility) {
     }

     public Details(String rName, String rAddress, double rPrice, String rArea, String rFacility, String rPath) {
     }

      public Details(int rId, String rName, String rAddress, double rPrice, String rArea, String rFacility, String rPath, Blob rImage) {
      }

//      public Details(int rId, String rName, String rAddress, String rFacility, String rAddress1, double rPrice, Blob rImage, String rArea, long ownerContact, String rFacility1) {
//      }
//
      public Details(int rId, String rName, String rAddress, String rFacility, String rAddress1, double rPrice, Blob rImage, String rArea, String rFacility1) {
      }

    public Details(String rName, String rAddress, double rPrice, String sellerName, String contact, String address, String rArea, String rFacility, String rPath) {
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getPrice() { return price; }
    public String getArea() { return area; }
    public String getFacility() { return facility; }
    public String getPath() { return path; }
}
