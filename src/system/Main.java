package system;
import java.util.InputMismatchException;
import java.util.Scanner;

import driver.Driver;
import driver.IDriver;
import driver.VehicleType;
import rider.IRider;
import rider.Rider;

public class Main {

    // Standard number of hyphens: 64
    // (----------------------------------------------------------------)

    // Private method that proccesses date inputs in the main menu option 12 (Add ride).
    private static IDateTime proccessDateInput() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Please enter the year: ");
            int year = scanner.nextInt();
            scanner.nextLine();

            if (year < 0) {
                System.out.println("\nFail; Year cannot be negative.");
                return null;
            }

            System.out.print("\nPlease enter the month: ");
            int month = scanner.nextInt();
            scanner.nextLine();

            if (month < 1 || month > 12) {
                System.out.println("\nFail; Month must be between 1-12");
                return null;
            }

            System.out.print("\nPlease enter the day: ");
            int day = scanner.nextInt();
            scanner.nextLine();

            if (day < 1 || day > 31) {
                System.out.println("\nFail to add ride; Day must be between 1-31");
                return null;
            }

            System.out.print("\nPlease enter the hour: ");
            int hour = scanner.nextInt();
            scanner.nextLine();

            if (hour < 0 || hour > 23) {
                System.out.println("\nFail; Hour must be between 0-23");
                return null;
            }

            System.out.print("\nPlease enter the minute: ");
            int minute = scanner.nextInt();
            scanner.nextLine();

            if (minute < 0 || minute > 59) {
                System.out.println("\nFail; Minute must be between 0-59");
                return null;
            }
            
            IDateTime date = new DateTime(year, month, day, hour, minute);
            return date;

        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("\nFail; Input must be an integer.");
            return null;
        }
    }

    // Private method that proccesses VehicleType input for main menu options 6 and 7.
    private static VehicleType proccessVehicleTypeInput() {
        Scanner scanner = new Scanner(System.in);

        int choice = -1;
        boolean tryAgain = true;
        while (tryAgain) {
            System.out.println("1. Sedan.\n2. Luxury Sedan.\n3. SUV.\n4. Van.\n0. Cancel.");
            System.out.println("----------------------------------------------------------------");
            System.out.print("Please select a vehicle type: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice <= 4 && choice >= 0)
                    tryAgain = false;

                else {
                    System.out.println("\nInvalid Input; Input must be between 0-4");
                    System.out.println("----------------------------------------------------------------");
                }

            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("\nInvalid Input; Input must be an integer.");
                System.out.println("----------------------------------------------------------------");
            }

        }
        switch (choice) {
            default:
                return null;

            case 1:
                return VehicleType.SEDAN;

            case 2:
                return VehicleType.LUXURY_SEDAN;

            case 3:
                return VehicleType.SUV;

            case 4:
                return VehicleType.VAN;

        }
    }

    private static <T> void printList(LinkedList<T> list) {
        int size = list.getSize();
        if (size == 0) {
            System.out.println("No results");
            return;
        }

        Node<T> current = list.getHead();

        for (int i = 1; i <= size; i++) {
            System.out.println("#" + i + "\n" + current.getData());
            if (i != size)
                System.out.println("----------------------------------------------------------------");
            current = current.getNext();
        }
    }

    // Private method that returns the logarithm of a number n to the base 2 cieled.
    private static double logBaseTwoCeiled(int n) {
        double result = (Math.log(n)/Math.log(2));                       // Loga (b) = ln(b)/ln(a)
        return Math.ceil(result);
    }

    public static void main(String[] args) {
       /*  IBST<Integer, Character> test = new BST<Integer,Character>();
        test.insert(345, 'K');
        test.insert(5, 'H');
        test.insert(800, 'A');
        test.insert(1000, 'L');
        test.insert(750, 'E');
        test.insert(200, 'D');
        test.insert(1111, 'Z');
        System.out.println(test.removeKey(200));
        printList(test.inOrder());
       */ Scanner scanner = new Scanner(System.in);
        IRideSharingSystem rideSharingSystem = new RideSharingSystem();
        System.out.println("Starting the Ride Sharing System...");
        System.out.println("Loading riders...");
        System.out.println("Riders loaded: "+rideSharingSystem.loadRidersFromCSV("src\\CSV Files\\riders_100.csv"));
         System.out.println("Loading drivers...");
        System.out.println("Drivers loaded: "+ rideSharingSystem.loadDriversFromCSV("src\\CSV Files\\drivers_30.csv"));
        System.out.println("Loading rides...");
        System.out.println("Rides loaded: "+rideSharingSystem.loadRidesFromCSV("src\\CSV Files\\rides_40.csv"));
        System.out.println("----------------------------------------------------------------");
        System.out.println("Welcome to the Ride Sharing System!");
        System.out.println("----------------------------------------------------------------");

        boolean isRunning = true;
        
        while (isRunning) {
            System.out.println("---(Main Menu)---\n"); // Main menu.
            System.out.println(
                    "1. List all riders.\n\n2. Search for a rider by ID.\n\n3. Search for riders by home city."
                            + "\n\n4. List all rides alphabetically by pickup location.\n\n5. Show the schedule of a rider or a driver."
                            +"\n\n6. Show the size, the height, and the smallest possible height of each of the nine indexes."
                            +"\n\n7. Add a rider.\n\n8. List the rides whose pickup time falls in a given range."
                            +"\n\n9. Find the available drivers of a given vehicle type for a given time slot."
                            + "\n\n10. Add a ride.\n\n11. Cancel a ride.\n\n12. Remove a rider."
                            + "\n\n0. Exit the program.");
            System.out.println("----------------------------------------------------------------");

            System.out.print("Please select an option: ");
            int option = -1;

            try {
                option = scanner.nextInt();
                scanner.nextLine(); // clear buffer

                if (option < 0 || option > 12) {
                    System.out.println("\nInvalid input; Input must be between 0-12");
                    System.out.println("----------------------------------------------------------------");
                    continue;
                }

            } catch (InputMismatchException e) {
                System.out.println();
                System.out.println("Invalid input; Input must be an integer.");
                System.out.println("----------------------------------------------------------------");
                scanner.nextLine();
                continue; // Display the main menu again and let user try again.
            }

            System.out.println("----------------------------------------------------------------");
            switch (option) {

                case 0: // Exit.
                    isRunning = false;
                    break;

                case 1:         // List all riders.
                    System.out.println("---(All Riders)---\n");
                    printList(rideSharingSystem.getAllRiders());
                    System.out.println("----------------------------------------------------------------");
                    break;

                case 2: {       // Search for a rider by ID.
                    
                    int riderId = 0;
                    System.out.print("Please enter the ID of the rider: ");
                    try {
                        riderId = scanner.nextInt(); // Possible input mismatch.
                        scanner.nextLine();
                        System.out.println();

                    } catch (InputMismatchException e) {
                        System.out.println();
                        System.out.println("Fail to search for rider; Invalid ID, must be an integer.");
                        scanner.nextLine();
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }
                    int nbKeyComp = rideSharingSystem.nbKeyCompRiderById(riderId);
                    IRider rider = rideSharingSystem.searchRiderById(riderId);
                    
                    if (rider == null) 
                        System.out.println("Found = false, number of key comparisons = "+nbKeyComp);
                    else
                        System.out.println("Found = true, number of key comparisons = "+nbKeyComp);

                    System.out.println("----------------------------------------------------------------");
                    break;
                }

                case 3:         // Search for riders by home city.
                    System.out.print("Please select a home city: ");
                    String homeCity = scanner.nextLine();
                    System.out.println("----------------------------------------------------------------");
                    System.out.println("---(All Riders From: " + homeCity + ")---\n");
                    printList(rideSharingSystem.searchRidersByHomeCity(homeCity));
                    System.out.println("----------------------------------------------------------------");
                    break;

                case 4:         // List all rides alphabetically by pickup location
                    System.out.println("---(All Rides Alphabetically by Pickup Location)---\n");
                    printList(rideSharingSystem.getAllRidesAlphabetically());
                    System.out.println("----------------------------------------------------------------");
                    break;

                case 5:   {     // Show the schedule of a rider or a driver.

                    int choice = -1;
                    boolean tryAgain = true;
                    while (tryAgain) {
                        System.out.println("1. Driver.\n2. Rider.\n0. Cancel.");
                        System.out.println("----------------------------------------------------------------");
                        System.out.print("Please select the type of person: ");

                        try {
                            choice = scanner.nextInt();
                            scanner.nextLine();
                            if (choice <= 2 && choice >= 0)
                            tryAgain = false;

                            else {
                            System.out.println("\nInvalid Input; Input must be between 0-2");
                            System.out.println("----------------------------------------------------------------");
                        }

                        } catch (InputMismatchException e) {
                            scanner.nextLine();
                            System.out.println("\nInvalid Input; Input must be an integer.");
                            System.out.println("----------------------------------------------------------------");
                            
                        }


                    }
                    System.out.println();
                    switch (choice) {
                        default:
                            break;

                        case 1:
                            int driverId = 0;
                            System.out.print("Please enter the ID of the driver: ");
                            try {
                                driverId = scanner.nextInt(); // Possible input mismatch.
                                scanner.nextLine();
                                System.out.println("----------------------------------------------------------------");

                            } catch (InputMismatchException e) {
                                System.out.println();
                                System.out.println("Fail to find driver; Invalid ID, must be an integer.");
                                scanner.nextLine();
                                System.out.println("----------------------------------------------------------------");
                                break;
                    
                            }
                            IDriver driver = rideSharingSystem.searchDriverById(driverId);
                            if (driver == null) {
                                System.out.println("Driver not found.");
                                System.out.println("----------------------------------------------------------------");
                            
                            } else {
                                System.out.println("---(Schedule of the driver "+driver.getName()+")---\n");
                                printList(driver.getSchedule().inOrder());
                                System.out.println("----------------------------------------------------------------");
                    
                            }
                            break;
                        
                        case 2:
                            int riderId = 0;
                            System.out.print("Please enter the ID of the rider: ");
                            try {
                                riderId = scanner.nextInt(); // Possible input mismatch.
                                scanner.nextLine();
                                System.out.println("----------------------------------------------------------------");

                            } catch (InputMismatchException e) {
                                System.out.println();
                                System.out.println("Fail to find rider; Invalid ID, must be an integer.");
                                scanner.nextLine();
                                System.out.println("----------------------------------------------------------------");
                                break;
                            }

                            IRider rider = rideSharingSystem.searchRiderById(riderId);
                            if (rider == null) {
                                System.out.println("Rider not found.");
                                System.out.println("----------------------------------------------------------------");
                            
                            } else {
                                System.out.println("---(Schedule of the rider "+rider.getName()+")---\n");
                                printList(rider.getSchedule().inOrder());
                                System.out.println("----------------------------------------------------------------");
                            }
                            break;                                      // Break from inner switch.
                    }
                    break;                                              // Break from outer switch.
                }
                          
                case 6:         // Show the size, the height, and the smallest possible height ⌈log2(n + 1)⌉ of each of the nine indexes.
                    System.out.println("---(Riders by ID)---\n");
                    int size1 = rideSharingSystem.indexSize(IndexName.RIDERS_BY_ID);
                    System.out.println("Size: "+size1);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.RIDERS_BY_ID));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size1+1));
                    System.out.println("----------------------------------------------------------------");


                    System.out.println("---(Riders by Name)---\n");
                    int size2 = rideSharingSystem.indexSize(IndexName.RIDERS_BY_NAME);
                    System.out.println("Size: "+size2);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.RIDERS_BY_NAME));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size2+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Riders by Home City)---\n");
                    int size3 = rideSharingSystem.indexSize(IndexName.RIDERS_BY_HOME_CITY);
                    System.out.println("Size: "+size3);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.RIDERS_BY_HOME_CITY));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size3+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Drivers by ID)---\n");
                    int size4 = rideSharingSystem.indexSize(IndexName.DRIVERS_BY_ID);
                    System.out.println("Size: "+size4);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.DRIVERS_BY_ID));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size4+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Drivers by Plate)---\n");
                    int size5 = rideSharingSystem.indexSize(IndexName.DRIVERS_BY_PLATE);
                    System.out.println("Size: "+size5);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.DRIVERS_BY_PLATE));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size5+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Drivers by Vehicle Type)---\n");
                    int size6 = rideSharingSystem.indexSize(IndexName.DRIVERS_BY_VEHICLE_TYPE);
                    System.out.println("Size: "+size6);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.DRIVERS_BY_VEHICLE_TYPE));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size6+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Rides by ID)---\n");
                    int size7 = rideSharingSystem.indexSize(IndexName.RIDES_BY_ID);
                    System.out.println("Size: "+size7);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.RIDES_BY_ID));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size7+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Rides by Pickup Location)---\n");
                    int size8 = rideSharingSystem.indexSize(IndexName.RIDES_BY_PICKUP_LOCATION);
                    System.out.println("Size: "+size8);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.RIDES_BY_PICKUP_LOCATION));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size8+1));
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Rides by Pickup Time)---\n");
                    int size9 = rideSharingSystem.indexSize(IndexName.RIDES_BY_PICKUP_TIME);
                    System.out.println("Size: "+size9);
                    System.out.println("Height: "+rideSharingSystem.indexHeight(IndexName.RIDES_BY_PICKUP_TIME));
                    System.out.println("Smallest possible height: "+logBaseTwoCeiled(size9+1));
                    System.out.println("----------------------------------------------------------------");

                    break;

                case 7:    {    // Add rider.
                    System.out.print("Please enter the name of the rider: ");
                    String riderName = scanner.nextLine();
                    System.out.println();

                    int riderId = 0;
                    System.out.print("Please enter the ID of the rider: ");
                    try {
                        riderId = scanner.nextInt(); // Possible input mismatch.
                        scanner.nextLine();
                        System.out.println();

                    } catch (InputMismatchException e) {
                        System.out.println();
                        System.out.println("Fail to add rider " + riderName + "; Invalid ID, must be an integer.");
                        scanner.nextLine();
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.print("Please enter the phone number of the rider: ");
                    String riderPhoneNumber = scanner.nextLine();
                    System.out.println();

                    System.out.print("Please enter the home city of the rider: ");
                    String riderHomeCity = scanner.nextLine();
                    System.out.println();

                    System.out.print("Please enter the email of the rider: ");
                    String riderEmail = scanner.nextLine();
                    System.out.println();

                    try {
                        IRider rider = new Rider(riderId, riderName, riderPhoneNumber, riderEmail, riderHomeCity);
                        if (!rideSharingSystem.addRider(rider)) {
                            System.out.println("Fail to add rider " + riderName + "; A rider with the same ID already exists.");
                            System.out.println("----------------------------------------------------------------");
                            break;
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Fail to add rider " + riderName + "; " + e.getMessage());
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("Rider " + riderName + " has been added successfully!");
                    System.out.println("----------------------------------------------------------------");
                    break;
                }
                case 8:         // List the rides whose pickup time falls in a given range.
                    System.out.println("---(From Pickup Time)---\n");
                    IDateTime from = proccessDateInput();
                    if (from == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }
                        

                    System.out.println("----------------------------------------------------------------");
                    System.out.println("---(To Pickup Time)---\n");
                    IDateTime to = proccessDateInput();
                    if (to == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }
                        

                    if (from.compareTo(to) > 0) {
                        System.out.println("\nFail; the \"from\" pickup time must be earlier than or at the \"to\" pickup time.");
                        System.out.println("----------------------------------------------------------------");

                    } else {
                        System.out.println("----------------------------------------------------------------");
                        System.out.println("---(Rides where pickup time is from "+from.format()+" to "+to.format()+")---\n");
                        printList(rideSharingSystem.searchRidesByPickupTimeRange(from, to));
                        System.out.println("----------------------------------------------------------------");
                    }
                    break;

                case 9:   {     // Find the available drivers of a given vehicle type for a given time slot.
                    System.out.println("---(Start of the Time Slot)---\n");
                    IDateTime start = proccessDateInput();
                    if (start == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("----------------------------------------------------------------");
                    System.out.println("---(End of the Time Slot)---\n");
                    IDateTime end = proccessDateInput();
                        if (end == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    ITimeSlot timeSlot = null;
                    try {
                        timeSlot = new TimeSlot(start, end);

                    } catch (IllegalArgumentException e) {
                        System.out.println("\nFail; "+e.getMessage());
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("----------------------------------------------------------------");
                    VehicleType vehicleType = proccessVehicleTypeInput();
                    if (vehicleType == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("----------------------------------------------------------------");
                    System.out.println("---(Available Drivers)---\n");
                    printList(rideSharingSystem.findAvailableDrivers(timeSlot, vehicleType));
                    System.out.println("----------------------------------------------------------------");
                    break;
                }

                case 10:        // Add ride.
                    boolean tryAgain = true;
                    int choice = -1;

                    while (tryAgain) {
                        System.out.println("1. Private Ride\n2. Shared Ride\n0. Cancel");
                        System.out.println("----------------------------------------------------------------");
                        System.out.print("Please select the type of ride: ");

                        try {
                            choice = scanner.nextInt();
                            scanner.nextLine();

                            if (choice >= 0 && choice <= 2)
                                tryAgain = false;

                            else {
                                System.out.println("\nInvalid input; Input must be between 0-2");
                                System.out.println("----------------------------------------------------------------");
                            }

                        } catch (InputMismatchException e) {
                            System.out.println("\nInvalid input; Input must be an integer.");
                            scanner.nextLine();
                            System.out.println("----------------------------------------------------------------");
                        }

                    }

                    if (choice == 0) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("----------------------------------------------------------------");

                    System.out.print("Please enter the pickup location: ");
                    String ridePickupLocation = scanner.nextLine();
                    System.out.println("----------------------------------------------------------------");

                    System.out.println("---(Pickup time)---\n");
                    IDateTime ridePickUpTime = proccessDateInput();

                    if (ridePickUpTime == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("----------------------------------------------------------------");
                    System.out.println("---(Dropoff Time)---\n");
                    IDateTime rideDropoffTime = proccessDateInput();

                    if (rideDropoffTime == null) {
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    ITimeSlot timeSlot = null;
                    try {
                        timeSlot = new TimeSlot(ridePickUpTime, rideDropoffTime);

                    } catch (IllegalArgumentException e) {
                        System.out.println("\nFail to add ride; "+e.getMessage());
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    System.out.println("----------------------------------------------------------------");

                    System.out.print("Please enter the dropoff location: ");
                    String rideDropOffLocation = scanner.nextLine();
                    System.out.println();

                    int rideDriverId = 0;
                    System.out.print("Please enter the ID of the driver: ");
                    try {
                        rideDriverId = scanner.nextInt(); // Possible input mismatch.
                        scanner.nextLine();
                        System.out.println();

                        if (rideSharingSystem.searchDriverById(rideDriverId) == null) {    
                            System.out.println("Fail to add ride; Driver with the ID "+rideDriverId+" Does not exist.");
                            System.out.println("----------------------------------------------------------------");
                            break;
                        }

                    } catch (InputMismatchException e) {
                        System.out.println();
                        System.out.println("Fail to add ride; driver ID must be an integer.");
                        scanner.nextLine();
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    switch (choice) {
                    
                        case 1:

                        int privateRiderId = 0;
                        System.out.print("Please enter the ID of the rider: ");
                        try {
                            privateRiderId = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println();

                            if (rideSharingSystem.searchRiderById(privateRiderId) == null) {    
                                System.out.println("Fail to add ride; Rider with the ID "+privateRiderId+" Does not exist.");
                                System.out.println("----------------------------------------------------------------");
                                break;
                            }

                        } catch (InputMismatchException e) {
                            scanner.nextLine();
                            System.out.println("\nFail to add ride; rider ID must be an integer.");
                            System.out.println("----------------------------------------------------------------");
                            break;
                        }

                        int privateRideResult = rideSharingSystem.schedulePrivateRide(ridePickupLocation, rideDropOffLocation, timeSlot, privateRiderId, rideDriverId);
                        
                        if (privateRideResult == -1)  
                            System.out.println("Fail to add ride; Ride time is conflicting with schedules of some people associated with it.");

                        else
                            System.out.println("Ride has been added successfully! And its ID is: "+privateRideResult);

                        System.out.println("----------------------------------------------------------------");
                        break;

                        case 2:
                        int numberOfRiders = 0;
                        System.out.print("Please enter the number of riders: ");

                        try {
                            numberOfRiders = scanner.nextInt();
                            scanner.nextLine();
                            int riderListSize = rideSharingSystem.indexSize(IndexName.RIDERS_BY_ID);
                            if (numberOfRiders < 2 || numberOfRiders > riderListSize) {
                                System.out.println("\nFail to add ride; Number of riders must be between 2-"+riderListSize);
                                System.out.println("----------------------------------------------------------------");
                                break;
                            }

                        } catch (InputMismatchException e) {
                            scanner.nextLine();
                            System.out.println("\nFail to add ride; Number of riders must be an integer.");
                            System.out.println("----------------------------------------------------------------");
                            break;
                        }

                        System.out.println("----------------------------------------------------------------");
                        System.out.println("---(Rider IDs)---\n");
                        boolean error = false;                           // To check whether to break from outer switch or not.
                        int[] riderIds = new int[numberOfRiders];
                        for (int i = 1; i <= numberOfRiders; i++) {
                            
                            int sharedRiderId = 0;
                            System.out.print("Please enter the ID of #"+i+" rider: ");

                            try {
                                sharedRiderId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.println();

                                if (rideSharingSystem.searchRiderById(sharedRiderId) == null) {    
                                    System.out.println("Fail to add ride; Rider with the ID "+sharedRiderId+" Does not exist.");
                                    error = true;
                                    System.out.println("----------------------------------------------------------------");
                                    break;                               // Break from inner loop.
                                }

                            } catch (InputMismatchException e) {
                                scanner.nextLine();
                                System.out.println("\nFail to add ride; rider ID must be an integer.");
                                error = true;
                                System.out.println("----------------------------------------------------------------");
                                break;
                            }

                            riderIds[i-1] = sharedRiderId;

                        }

                        if (error)
                            break;

                        int sharedRideResult = rideSharingSystem.scheduleSharedRide(ridePickupLocation, rideDropOffLocation, timeSlot, riderIds, rideDriverId);

                         if (sharedRideResult == -1) 
                            System.out.println("Fail to add ride; Ride time is conflicting with schedules of some people associated with it or riders have duplicate IDs.");
                        else
                            System.out.println("Ride has been added successfully! And its ID is: "+sharedRideResult);
                        
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    break;

                case 11:    {    // Cancel a ride.
                    int rideId = 0;
                    System.out.print("Please enter ID of the ride: ");
                    try {
                        rideId = scanner.nextInt(); // Possible input mismatch.
                        scanner.nextLine();
                        System.out.println();

                    } catch (InputMismatchException e) {
                        System.out.println();
                        System.out.println("Fail to cancel ride; Invalid ID, must be an integer.");
                        scanner.nextLine();
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    boolean result = rideSharingSystem.cancelRide(rideId);
                    if (!result) 
                        System.out.println("Fail to cancel ride; ride with the ID "+rideId+" does not exist.");
                    else
                        System.out.println("Ride has been canceled successfully!");

                    System.out.println("----------------------------------------------------------------");
                    break;
                }
                case 12:   {     // Remove a rider.
                    int riderId = 0;
                    System.out.print("Please enter ID of the rider: ");
                    try {
                        riderId = scanner.nextInt(); // Possible input mismatch.
                        scanner.nextLine();
                        System.out.println();

                    } catch (InputMismatchException e) {
                        System.out.println();
                        System.out.println("Fail to remove rider; Invalid ID, must be an integer.");
                        scanner.nextLine();
                        System.out.println("----------------------------------------------------------------");
                        break;
                    }

                    boolean result = rideSharingSystem.removeRider(riderId);
                     if (!result) 
                        System.out.println("Fail to remove rider; rider with ID "+riderId+" does not exist.");
                    else
                        System.out.println("Rider has been removed successfully!");

                    System.out.println("----------------------------------------------------------------");
                    break;

                }
            }
        }

    }

}
