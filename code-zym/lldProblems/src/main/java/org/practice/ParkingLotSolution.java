package org.practice;
/* ****** Copy this default code to your local code editor
and after completing solution, paste it back here for testing ******** */

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLotSolution implements Q07ParkingLotInterface {
    private Helper07 helper;
    Map<Integer, IParkingStrategy> parkingStrategyMap;
    IParkingFloor[] parkingFloors;
    SearchIndex searchIndex;

    public ParkingLotSolution() {
    }

    public void init(Helper07 helper, Integer[][][] parking) {
        this.helper = helper;
        helper.println("parking lot initialized");
        searchIndex = new SearchIndex();
        parkingFloors = new IParkingFloor[parking.length];
        for (int i = 0; i < parking.length; i++) {
            parkingFloors[i] = new ParkingFloor(i, parking[i], new int[]{2, 4});
        }
        parkingStrategyMap = Map.of(
                0, new NearestParkingStrategy(helper),
                1, new MaxFreeParkingFloorStrategy(helper)
        );

    }

    // returns spotId, e.g. 2-0-11 which is parking spot at parking[2][0][11]
    public String park(int vehicleType, String vehicleNumber, String ticketId, int parkingStrategy) {
        IParkingStrategy strategy = parkingStrategyMap.get(parkingStrategy);
        Spot spot = strategy.getParkingSpot(vehicleType, parkingFloors);
        if (spot == null) return "";
        boolean isReserved = parkingFloors[spot.floor].reserve(spot);
        if (!isReserved) return "";
        searchIndex.put(vehicleNumber, spot.toString());
        searchIndex.put(spot.toString(), vehicleNumber);
        searchIndex.put(ticketId, spot.toString());
        return spot.toString();
    }

    // spotId : 2-0-11 which is parking spot at parking[2][0][11]
    public boolean removeVehicle(String spotId) {
        Spot spot = new Spot(spotId);
        if (spot.floor < 0 || spot.floor >= parkingFloors.length) return false;

        IParkingFloor floor = parkingFloors[spot.floor];
        if (!floor.removeVehicle(spot)) return false;

        String vehicle = searchIndex.get(spotId);
        String ticket = searchIndex.get(vehicle);
        searchIndex.remove(spotId);
        searchIndex.remove(vehicle);
        searchIndex.remove(ticket);
        return true;
    }

    // query is either vehicleNumber or ticketId
    public String searchVehicle(String query) {
        if(searchIndex.get(query) == null) return "";
        return searchIndex.get(query);
    }

    public int getFreeSpotsCount(int floor, int vehicleType) {
        if (floor < 0 || floor >= parkingFloors.length) return -1;

        return parkingFloors[floor].getFreeSpotCount(vehicleType);
    }
}

interface IParkingFloor
{
 boolean reserve(Spot spotId);
 boolean removeVehicle(Spot spotId);
 Spot getParkingSpot(int vehicleType);
 int getFreeSpotCount(int vehicleType);
}
class ParkingFloor implements IParkingFloor {
    Integer[][] parking;
    boolean[][] reserved;
    Map<Integer, AtomicInteger> freeSpotsMap;
    int floor;

    public ParkingFloor(int floor, Integer[][] parking, int[] vehicleTypes) {
        this.parking = parking;
        this.floor = floor;
        reserved = new boolean[parking.length][parking[0].length];
        freeSpotsMap = new HashMap<>();
        for (int t : vehicleTypes) freeSpotsMap.put(t, new AtomicInteger());
        for (int i = 0; i < parking.length; i++)
            for (int j = 0; j < parking[i].length; j++)
                if (parking[i][j] != 0) freeSpotsMap.get(parking[i][j]).incrementAndGet();
    }

    @Override
    //spot id format: 1-0-2
    public boolean reserve(Spot spot) {
        if (reserved[spot.row][spot.col]) return false;
        reserved[spot.row][spot.col] = true;
        int vehicleType = parking[spot.row][spot.col];
        freeSpotsMap.get(vehicleType).addAndGet(-1);
        return true;
    }

    @Override
    public boolean removeVehicle(Spot spot) {
        if (!reserved[spot.row][spot.col]) return false;
        reserved[spot.row][spot.col] = false;
        int vehicleType = parking[spot.row][spot.col];
        freeSpotsMap.get(vehicleType).addAndGet(1);
        return true;
    }

    @Override
    public Spot getParkingSpot(int vehicleType) {
        for (int i = 0; i < parking.length; i++) {
            for (int j = 0; j < parking[0].length; j++) {
                if (!reserved[i][j] && parking[i][j] == vehicleType) {
                    return new Spot(floor, i, j);
                }
            }
        }
        return null;
    }

    @Override
    public int getFreeSpotCount(int vehicleType) {
        return freeSpotsMap.get(vehicleType).get();
    }
}

interface IParkingStrategy{
 Spot getParkingSpot(int vehicleType, IParkingFloor[] floors);
}

class NearestParkingStrategy implements IParkingStrategy {
    Helper07 helper07 = new Helper07();
    public NearestParkingStrategy(Helper07 helper){
        helper07 = helper;
    }
    @Override
    public Spot getParkingSpot(int vehicleType, IParkingFloor[] floors) {
        for (IParkingFloor floor : floors) {
            Spot spot = floor.getParkingSpot(vehicleType);
            if (spot != null) return spot;
        }
        return null;
    }
}

class MaxFreeParkingFloorStrategy implements IParkingStrategy {
    Helper07 helper07 = new Helper07();
    public MaxFreeParkingFloorStrategy(Helper07 helper){
        helper07 = helper;
    }
    @Override
    public Spot getParkingSpot(int vehicleType, IParkingFloor[] floors) {
        int maxCount = 0;
        int floor = -1;
        for(int i = 0; i < floors.length; i++){
            int count = floors[i].getFreeSpotCount(vehicleType);
            if(count > maxCount){
                floor = i;
                maxCount = count;
            }
        }

        if(floor == -1) return null;

        Spot spot = floors[floor].getParkingSpot(vehicleType);
        helper07.println("Max Free Parking: " + vehicleType + " " + spot);
        return spot;
    }
}

class Spot{
    public int floor;
    public int row;
    public int col;
    public Spot(int floor, int row, int col){
        this.floor = floor;
        this.row = row;
        this.col = col;
    }
    public Spot(String spotId){
        String[] tokens = spotId.split("-");
        floor = Integer.parseInt(tokens[0]);
        row = Integer.parseInt(tokens[1]);
        col = Integer.parseInt(tokens[2]);
    }

    @Override
    public String toString() {
        return floor + "-" + row + "-" + col;
    }
}

class SearchIndex{
    final Map<String, String> index = new HashMap<>();
    public void put(String key, String value){
        index.put(key, value);
    }
    public String get(String key){
        return index.get(key);
    }
    public void remove(String key){
        if(index.containsKey(key)) index.remove(key);
    }
}



// uncomment below code in case you are using your local ide and
// comment it back again back when you are pasting completed solution in the online CodeZym editor
// this will help avoid unwanted compilation errors and get method autocomplete in your local code editor.



 interface Q07ParkingLotInterface {
 void init(Helper07 helper, Integer [][][] parking);
 String park(int vehicleType, String vehicleNumber, String ticketId, int parkingStrategy);
 boolean removeVehicle(String spotId);
 String searchVehicle(String query);
 int getFreeSpotsCount(int floor, int vehicleType);
 }
 class Helper07{
    void print(String s){System.out.print(s);} void println(String s){print(s+"\n");}
}

