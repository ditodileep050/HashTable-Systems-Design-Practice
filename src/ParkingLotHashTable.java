import java.util.*;

public class ParkingLotHashTable {

    private String[] parking = new String[10];

    public int parkVehicle(String plate) {

        int hash = Math.abs(plate.hashCode()) % parking.length;

        while (parking[hash] != null) {
            hash = (hash + 1) % parking.length;
        }

        parking[hash] = plate;

        return hash;
    }

    public void showParking() {
        System.out.println(Arrays.toString(parking));
    }

    public static void main(String[] args) {

        ParkingLotHashTable lot = new ParkingLotHashTable();

        lot.parkVehicle("ABC123");
        lot.parkVehicle("XYZ999");

        lot.showParking();
    }
}