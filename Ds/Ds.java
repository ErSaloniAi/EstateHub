package Ds;
import realestate.*;

public class Ds {
}
class SLL{

    class Node {
        City data;
        Node next;

        Node(City data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

        // Insert at end
        public void insert(City c) {
            Node newNode = new Node(c);
            if (head == null) {
                head = newNode;
                return;
            }
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        // Display all cities
        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.println("City No: " + temp.data.cityNo +
                        ", Name: " + temp.data.cityName +
                        ", Flats: " + temp.data.totalFlat +
                        ", Bunglows: " + temp.data.totalBunglow +
                        ", Tenements: " + temp.data.totalTenement +
                        ", RowHouses: " + temp.data.totalRow_house +
                        ", Villas: " + temp.data.total_villa +
                        ", Total: " + temp.data.total);
                temp = temp.next;
            }
        }

        // Search by city name
        public City search(String cityName) {
            Node temp = head;
            while (temp != null) {
                if (temp.data.cityName.equalsIgnoreCase(cityName)) {
                    return temp.data;
                }
                temp = temp.next;
            }
            return null; // not found
        }

        // Delete by city name
        public void delete(String cityName) {
            if (head == null) return;

            // If head is the city
            if (head.data.cityName.equalsIgnoreCase(cityName)) {
                head = head.next;
                return;
            }

            Node prev = head;
            Node curr = head.next;
            while (curr != null) {
                if (curr.data.cityName.equalsIgnoreCase(cityName)) {
                    prev.next = curr.next;
                    return;
                }
                prev = curr;
                curr = curr.next;
            }
        }
    }
class PropertyNode {
    int propertyId;
    double price;
    PropertyNode left, right;

    public PropertyNode(int propertyId, double price) {
        this.propertyId = propertyId;
        this.price = price;
        this.left = this.right = null;
    }
}