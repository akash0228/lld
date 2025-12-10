package com.akash.lld.parkinglot;

import com.akash.lld.parkinglot.managers.ParkingManager;
import com.akash.lld.parkinglot.managers.SearchManager;
import com.akash.lld.parkinglot.models.ParkingFloor;
import com.akash.lld.parkinglot.models.ParkingResult;
import com.akash.lld.parkinglot.models.ParkingSpot;
import com.akash.lld.parkinglot.strategies.NearestParkingStrategy;
import com.akash.lld.parkinglot.strategies.ParkingStrategy;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        ParkingFloor[] floors = new ParkingFloor[2];

            for(int floor = 0; floor<2; floor++){
                ParkingSpot[][] parkingSpots = new ParkingSpot[5][5];
                for(int i=0; i<5; i++){
                    for(int j=0; j<5; j++){
                        if ((i+j)%2==0){
                            parkingSpots[i][j] = new ParkingSpot(floor+"-"+i+"-"+j, 0);
                        }
                        else{
                            parkingSpots[i][j] = new ParkingSpot(floor+"-"+i+"-"+j, 1);
                        }
                    }
                }
                floors[floor] = new ParkingFloor(parkingSpots);
            }

        NearestParkingStrategy nearestParkingStrategy = new NearestParkingStrategy();
        ParkingStrategy[] parkingStrategies = {nearestParkingStrategy};

        int[] vehicleTypes = {0,1};

        ParkingManager parkingManager = new ParkingManager(parkingStrategies, floors);
        SearchManager searchManager = new SearchManager();

        Scanner sc = new Scanner(System.in);

        boolean end = false;
        while(!end){
            System.out.println("Please Select Preferred Option");
            System.out.println("1. Park");
            System.out.println("2. Remove");
            System.out.println("3. Search");
            System.out.println("4. getFreeSpotCount");
            System.out.println("5. end");
            System.out.println(" ");

            int selectedOption = sc.nextInt();
            sc.nextLine();
            switch (selectedOption){
                case 1 :
                    System.out.println(park(parkingManager, floors,searchManager, sc));
                    break;
                case 2 :
                    removeVehicle(floors, sc, parkingManager);
                    break;
                case 3 :
                    System.out.println(search(searchManager, sc));
                    break;
                case 4 :
                    System.out.println(getFreeSpotCount(parkingManager, sc));
                    break;
                case 5 :
                    end = true;
            }

        }

        sc.close();
    }

    static ParkingResult park(ParkingManager parkingManager, ParkingFloor[] floors, SearchManager searchManager, Scanner sc){

        System.out.println("Please Select Preferred Strategy");
        System.out.println("1. Near");
        System.out.println("2. Far");
        System.out.println(" ");
        int strategy = sc.nextInt()-1;
        sc.nextLine();

        System.out.println("Please select Vehicle type");
        System.out.println("1. 2-Wheeler");
        System.out.println("2. 4-Wheeler");
        System.out.println(" ");
        int vehicleType = sc.nextInt()-1;
        sc.nextLine();

        System.out.println("Please Enter Vehicle Number");
        System.out.println(" ");
        String vehicleNumber = sc.nextLine();

        ParkingResult parkingResult = parkingManager.park(strategy, vehicleType, vehicleNumber);
        searchManager.index(parkingResult);
        return parkingResult;
    }

    static void removeVehicle(ParkingFloor[] floors, Scanner sc, ParkingManager parkingManager){
        System.out.println("Please Enter SpotId");
        String spotId = sc.nextLine();

        parkingManager.removeVehicle(spotId);
    }

    static ParkingResult search(SearchManager searchManager,Scanner sc){
        System.out.println("Please enter any of the following: ");
        System.out.println("1. SpotId");
        System.out.println("2. Vehicle Number");
        System.out.println("2. TicketId");
        System.out.println(" ");

        String query = sc.nextLine();

        return searchManager.searchVehicle(query);
    }

    static int getFreeSpotCount(ParkingManager parkingManager, Scanner sc){
        System.out.println("Please select Vehicle type");
        System.out.println("1. 2-Wheeler");
        System.out.println("2. 4-Wheeler");
        System.out.println(" ");


        int vehicleType = sc.nextInt()-1;

        return parkingManager.getFreeSpotCount(vehicleType);
    }
}
