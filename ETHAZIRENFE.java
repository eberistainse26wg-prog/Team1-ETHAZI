import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class ETHAZIRENFE {
    static Train[] lastResults = new Train[40];
    static int lastResultsCount = 0;
    static int lastStartId = -1;
    static int lastEndId = -1;
    static int nextReservationId = 2;

    public static class Train {
        int train_id;
        int route_id;
        String departure_time;
        String date;
        boolean[][] free_seats = new boolean[100][4];

        public Train(int train_id, int route_id, String departure_time, String date) {
            this.train_id = train_id;
            this.route_id = route_id;
            this.departure_time = departure_time;
            this.date = date;
            for (int i = 0; i < free_seats.length; i++) {
                for (int j = 0; j < free_seats[i].length; j++) {
                    free_seats[i][j] = true;
                }
            }
        }

        public static void FillTrain(String[] seats) {
            int SeatRow = 1;
            for (int i = 0; i < seats.length; i++) {
                if (i % 4 == 0) {
                    seats[i] = SeatRow + "A";
                    seats[i + 1] = SeatRow + "B";
                    seats[i + 2] = SeatRow + "C";
                    seats[i + 3] = SeatRow + "D";
                    SeatRow++;
                }
            }
        }

        public static void DisplayTrain(String[] seats) {
            for (int i = 0; i < seats.length; i++) {
                if (i % 4 == 0 && i < 396) {
                    System.out.println();
                    System.out.print(seats[i] + "\t\t");
                } else if (i % 4 != 0 && i < 396) {
                    System.out.print(seats[i] + "\t\t");
                }
                if (i >= 396 && i % 4 == 0) {
                    System.out.println();
                    System.out.print(seats[i] + "\t");
                }
                if (i > 396 && i % 4 != 0) {
                    System.out.print(seats[i] + "\t");
                }
            }
            System.out.println();
        }
    }

    public static class Route {
        int route_id;
        String name;
        String Total_time;
        int start_station_id;
        int end_station_id;
        int[] station_ids;
        int[] times_between_stations;

        public Route(int route_id, String name, String Total_time, int start_station_id, int end_station_id, int[] station_ids, int[] times_between_stations) {
            this.route_id = route_id;
            this.name = name;
            this.Total_time = Total_time;
            this.start_station_id = start_station_id;
            this.end_station_id = end_station_id;
            this.station_ids = station_ids;
            this.times_between_stations = times_between_stations;
        }
    }

    public static class Passenger {
        int passenger_id;
        String name;
        String surname;
        String DNI;
        String Email;
        int phone_number;
        String username;
        String password;

        public Passenger(int passenger_id, String name, String surname, String DNI, String Email, int phone_number, String username, String password) {
            this.passenger_id = passenger_id;
            this.name = name;
            this.surname = surname;
            this.DNI = DNI;
            this.Email = Email;
            this.phone_number = phone_number;
            this.username = username;
            this.password = password;
        }
    }

    public static class Reservation {
        int reservation_id;
        int passenger_id;
        int starting_station_id;
        int ending_station_id;
        int train_id;
        String reservation_code;
        String reservation_date_time;
        String travel_date_time;
        String[] seats;
        double total_price;

        public Reservation(int reservation_id, int passenger_id, int starting_station_id, int ending_station_id, int train_id, String reservation_code, String reservation_date_time, String travel_date_time, String[] seats, double total_price) {
            this.reservation_id = reservation_id;
            this.passenger_id = passenger_id;
            this.starting_station_id = starting_station_id;
            this.ending_station_id = ending_station_id;
            this.train_id = train_id;
            this.reservation_code = reservation_code;
            this.reservation_date_time = reservation_date_time;
            this.travel_date_time = travel_date_time;
            this.seats = seats;
            this.total_price = total_price;
        }
    }

    public static class Station {
        int station_id;
        String name;

        public Station(int station_id, String name) {
            this.station_id = station_id;
            this.name = name;
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Station[] stations = {
                new Station(1, "Madrid Atocha"),
                new Station(2, "Barcelona Sants"),
                new Station(3, "Valencia Joaquin Sorolla"),
                new Station(4, "Sevilla Santa Justa"),
                new Station(5, "Zaragoza-Delicias"),
                new Station(6, "Malaga Maria Zambrano"),
                new Station(7, "Cordoba Central"),
                new Station(8, "Valladolid-Campo Grande"),
                new Station(9, "Alicante-Terminal"),
                new Station(10, "Bilbao-Abando"),
                new Station(11, "Donostia-San Sebastian"),
                new Station(12, "A Coruna"),
                new Station(13, "Santiago de Compostela"),
                new Station(14, "Oviedo"),
                new Station(15, "Murcia del Carmen"),
                new Station(16, "Granada"),

        };

        Route[] routes = {
                new Route(1, "Madrid-Barcelona", "2.75", 1, 2, new int[]{1, 5, 2}, new int[]{75, 90}),
                new Route(2, "Madrid-Sevilla", "2.50", 1, 4, new int[]{1, 7, 4}, new int[]{100, 50}),
                new Route(3, "Madrid-Valencia", "1.90", 1, 3, new int[]{1, 3}, new int[]{114}),
                new Route(4, "Madrid-Valladolid", "1.00", 1, 8, new int[]{1, 8}, new int[]{60}),
                new Route(5, "Barcelona-Alicante", "4.55", 2, 9, new int[]{2, 3, 9}, new int[]{160, 113}),
                new Route(6, "Madrid-Malaga", "2.75", 1, 6, new int[]{1, 7, 6}, new int[]{105, 60}),
                new Route(7, "Bilbao-San Sebastian", "1.50", 10, 11, new int[]{10, 11}, new int[]{90}),
                new Route(8, "A Coruna-Santiago", "0.50", 12, 13, new int[]{12, 13}, new int[]{30}),
                new Route(9, "Murcia-Alicante", "0.80", 15, 9, new int[]{15, 9}, new int[]{48}),
                new Route(10, "Granada-Malaga", "1.25", 16, 6, new int[]{16, 6}, new int[]{75}),
                new Route(11, "Oviedo-Valladolid", "2.50", 14, 8, new int[]{14, 8}, new int[]{150}),
                new Route(12, "Madrid-Zaragoza", "1.25", 1, 5, new int[]{1, 5}, new int[]{75}),

        };

        Train[] trains = {
                new Train(1, 1, "08:00:00", "12/02"),
                new Train(2, 2, "09:30:00", "12/02"),
                new Train(3, 3, "10:00:00", "12/03"),
                new Train(4, 4, "07:00:00", "12/02"),
                new Train(5, 5, "11:00:00", "12/02"),
                new Train(6, 6, "12:00:00", "12/01"),
                new Train(7, 7, "08:30:00", "12/03"),
                new Train(8, 8, "14:00:00", "12/02"),
                new Train(9, 9, "16:00:00", "12/01"),
                new Train(10, 10, "17:00:00", "12/02"),
                new Train(11, 11, "09:00:00", "12/02"),
                new Train(12, 12, "18:00:00", "12/03"),
                // Extra trains on the same routes (needed to be able to change date/time of a reservation)
                new Train(13, 1, "14:00:00", "12/02"),
                new Train(14, 1, "08:00:00", "12/03"),
                new Train(15, 1, "18:30:00", "12/01"),
                new Train(16, 2, "15:00:00", "12/02"),
                new Train(17, 3, "10:00:00", "12/02"),
                new Train(18, 3, "16:00:00", "12/03"),
                new Train(19, 7, "13:00:00", "12/02"),
                new Train(20, 12, "09:30:00", "12/03"),
        };

        double[][] prices = new double[stations.length][stations.length];
        FillPrices(prices);

        Passenger[] passengers = new Passenger[50];
        passengers[0] = new Passenger(1, "Ane", "Etxebarria", "12345678A", "ane@email.com", 600123456, "ane_e", "1234");
        passengers[1] = new Passenger(2, "Jon", "Garcia", "87654321B", "jon@email.com", 611222333, "jon_g", "abcd");

        Reservation[] reservations = new Reservation[100];
        // Sample reservation (train 1, Madrid Atocha -> Barcelona Sants, seats 1A and 1B)
        String[] sampleSeats = {"1A", "1B"};
        reservations[0] = new Reservation(1, 1, 1, 2, 1, "ERR01", "11/30 13:00:00", "12/02 08:00:00", sampleSeats, round2(prices[0][1] * 2));
        setSeats(trains[0].free_seats, sampleSeats, false);

        int option = 0;


        while (option != 6) {
            DisplayMenu();
            System.out.print("Select an option: ");
            option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    searchTrains(sc, stations, routes, trains, prices);
                    break;
                case 2:
                    buyTicket(sc, stations, routes, trains, prices, passengers, reservations);
                    break;
                case 3:
                    checkReservation(sc, stations, routes, trains, passengers, reservations);
                    break;
                case 4:
                    modifyReservation(sc, stations, routes, trains, passengers, prices, reservations);
                    break;
                case 5:
                    cancelReservation(sc, stations, routes, trains, passengers, reservations);
                    break;
                case 6:
                    System.out.println("Shutting the program down...");
                    break;
                default:
                    System.out.println("Invalid input, please use a number described on the menu.");
            }
        }
        sc.close();
    }

    public static boolean searchTrains(Scanner sc, Station[] stations, Route[] routes, Train[] trains, double[][] prices) {
        System.out.println("\n--- SEARCH FOR TRAIN ---");
        System.out.print("Available stations: ");
        for (int i = 0; i < stations.length; i++) {
            System.out.print(stations[i].name);
            if (i < stations.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.print("Enter the start station: ");
        String userStartStation = sc.nextLine().trim();

        System.out.print("Enter the end station: ");
        String userEndStation = sc.nextLine().trim();

        System.out.print("Enter the date (MM/DD, e.g., 12/02): ");
        String userTrainDate = sc.nextLine().trim();

        System.out.print("Enter the time (HH:mm) or press Enter to skip: ");
        String userTime = sc.nextLine().trim();

        int startId = -1;
        int endId = -1;

        for (Station s : stations) {
            if (s.name.equalsIgnoreCase(userStartStation)) {
                startId = s.station_id;
            }
            if (s.name.equalsIgnoreCase(userEndStation)) {
                endId = s.station_id;
            }
        }

        if (startId == -1 || endId == -1) {
            System.out.println("Error: One or both stations do not exist.");
            return false;
        }
        if (startId == endId) {
            System.out.println("Error: The start and end stations must be different.");
            return false;
        }
        if (!isValidDate(userTrainDate)) {
            System.out.println("Error: The date is not valid (use MM/DD).");
            return false;
        }
        int userMinutes = -1;
        if (!userTime.isEmpty()) {
            if (!isValidTime(userTime)) {
                System.out.println("Error: The time is not valid (use HH:mm).");
                return false;
            }
            userMinutes = timeToMinutes(userTime);
        }

        lastResultsCount = 0;
        System.out.println();
        for (Train t : trains) {
            if (t == null || lastResultsCount >= 40 || !t.date.equals(userTrainDate)) {
                continue;
            }
            Route r = findRoute(routes, t.route_id);
            if (r == null) {
                continue;
            }
            int startIndex = stationIndex(r, startId);
            int endIndex = stationIndex(r, endId);
            if (startIndex < 0 || endIndex <= startIndex) {
                continue;
            }
            int departure = timeToMinutes(t.departure_time) + minutesFromStart(r, startId);
            int arrival = timeToMinutes(t.departure_time) + minutesFromStart(r, endId);
            if (userMinutes != -1 && Math.abs(departure - userMinutes) > 60) {
                continue;
            }
            lastResults[lastResultsCount] = t;
            lastResultsCount++;
            System.out.println(lastResultsCount + ". Train " + t.train_id + " | " + r.name + " | " + t.date
                    + " | Departure: " + minutesToTime(departure) + " | Arrival: " + minutesToTime(arrival)
                    + " | Free seats: " + countFreeSeats(t.free_seats)
                    + " | Price per seat: " + prices[startId - 1][endId - 1] + " EUR");
        }

        if (lastResultsCount == 0) {
            System.out.println("No trains found for that route and date.");
            return false;
        }
        lastStartId = startId;
        lastEndId = endId;
        return true;
    }

    public static void buyTicket(Scanner sc, Station[] stations, Route[] routes, Train[] trains, double[][] prices, Passenger[] passengers, Reservation[] reservations) {
        System.out.println("\n--- BUY TICKET ---");
        if (lastResultsCount == 0) {
            System.out.println("No train search has been done yet. Let's search first.");
            if (!searchTrains(sc, stations, routes, trains, prices)) {
                return;
            }
        }

        System.out.print("Enter the number of the train you want (0 to cancel): ");
        int choice = readInt(sc);
        if (choice < 1 || choice > lastResultsCount) {
            System.out.println("Purchase cancelled.");
            return;
        }
        Train train = lastResults[choice - 1];

        Passenger passenger = login(sc, passengers);
        if (passenger == null) {
            return;
        }

        int slot = -1;
        for (int i = 0; i < reservations.length && slot == -1; i++) {
            if (reservations[i] == null) {
                slot = i;
            }
        }
        if (slot == -1) {
            System.out.println("No more reservations can be saved.");
            return;
        }

        System.out.print("How many seats? ");
        int quantity = readInt(sc);
        if (quantity < 1) {
            System.out.println("Invalid number of seats.");
            return;
        }

        String[] labels = assignSeats(train.free_seats, quantity);
        if (labels == null) {
            System.out.println("There are not enough free seats on this train.");
            return;
        }

        Route r = findRoute(routes, train.route_id);
        int travelMinutes = timeToMinutes(train.departure_time) + minutesFromStart(r, lastStartId);
        String code = String.format("ERR%02d", nextReservationId);
        double total = round2(prices[lastStartId - 1][lastEndId - 1] * quantity);
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd HH:mm:ss"));

        reservations[slot] = new Reservation(nextReservationId, passenger.passenger_id, lastStartId, lastEndId, train.train_id,
                code, now, train.date + " " + minutesToTime(travelMinutes), labels, total);
        nextReservationId++;
        setSeats(train.free_seats, labels, false);

        System.out.println("\nReservation done. Code: " + code);
        System.out.print("Seats: ");
        for (int i = 0; i < labels.length; i++) {
            System.out.print(labels[i] + (i < labels.length - 1 ? ", " : ""));
        }
        System.out.println("\nPrice: " + total + " EUR");

        changeSeats(sc, reservations[slot], trains, prices);
    }

    public static void changeSeats(Scanner sc, Reservation reservation, Train[] trains, double[][] prices) {
        Train train = findTrain(trains, reservation.train_id);
        boolean[][] free = train.free_seats;
        String[] current = reservation.seats;

        System.out.print("\nCurrent seats: ");
        for (int i = 0; i < current.length; i++) {
            System.out.print(current[i] + " ");
        }
        System.out.println("\nCurrent price: " + reservation.total_price + " EUR");

        System.out.print("Do you want to choose the seats manually? (+5% per changed seat) (yes/no): ");
        if (!sc.nextLine().trim().equalsIgnoreCase("yes")) {
            System.out.println("No changes were made to the seats.");
            return;
        }

        // 1. Show the free seats of the train
        System.out.println("\nFree seats on the train:");
        for (int i = 0; i < free.length; i++) {
            for (int j = 0; j < free[i].length; j++) {
                String seat = seatLabel(i, j);
                if (free[i][j]) {
                    System.out.print("[" + seat + "] ");
                } else {
                    System.out.print("[ XX ] ");
                }
                if (j == 1) {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        String[] newSeats = new String[current.length];
        int changed = 0;
        for (int i = 0; i < current.length; i++) {
            boolean ok = false;
            while (!ok) {
                System.out.print("Enter new seat " + (i + 1) + " (e.g., 1C): ");
                String code = sc.nextLine().trim().toUpperCase();
                int[] position = parseSeat(code, free.length);
                if (position == null) {
                    System.out.println("Invalid seat (rows: 1-" + free.length + ", letters: A-D).");
                    continue;
                }
                boolean repeated = false;
                for (int k = 0; k < i; k++) {
                    if (newSeats[k].equals(code)) {
                        repeated = true;
                    }
                }
                boolean wasMine = false;
                for (int k = 0; k < current.length; k++) {
                    if (current[k].equalsIgnoreCase(code)) {
                        wasMine = true;
                    }
                }
                if (repeated) {
                    System.out.println("You have already chosen that seat.");
                } else if (free[position[0]][position[1]] || wasMine) {
                    newSeats[i] = code;
                    ok = true;
                    if (!wasMine) {
                        changed++;
                    }
                } else {
                    System.out.println("That seat is occupied.");
                }
            }
        }

        setSeats(free, current, true);
        setSeats(free, newSeats, false);

        double ticketPrice = prices[reservation.starting_station_id - 1][reservation.ending_station_id - 1];
        reservation.total_price = round2(reservation.total_price + changed * ticketPrice * 0.05);
        reservation.seats = newSeats;

        System.out.println("Seats changed! New price: " + reservation.total_price + " EUR");
    }

    public static void modifyReservation(Scanner sc, Station[] stations, Route[] routes, Train[] trains, Passenger[] passengers, double[][] prices, Reservation[] reservations) {
        System.out.println("\n--- MODIFY RESERVATION ---");
        System.out.print("Enter the reservation code (e.g., ERR01): ");
        String code = sc.nextLine().trim();
        int index = findReservationIndex(reservations, code);
        if (index == -1) {
            System.out.println("No reservation was found with that code.");
            return;
        }
        Reservation reservation = reservations[index];
        displayReservation(reservation, stations, routes, trains, passengers);

        System.out.println("What do you want to change?");
        System.out.println("1. Date");
        System.out.println("2. Time");
        System.out.println("3. Seats");
        System.out.println("4. Everything");
        System.out.println("5. Back");
        System.out.print("Choose (1-5): ");
        int choice = readInt(sc);

        switch (choice) {
            case 1:
                changeTrain(sc, reservation, routes, trains, true);
                break;
            case 2:
                changeTrain(sc, reservation, routes, trains, false);
                break;
            case 3:
                changeSeats(sc, reservation, trains, prices);
                break;
            case 4:
                changeTrain(sc, reservation, routes, trains, true);
                changeTrain(sc, reservation, routes, trains, false);
                changeSeats(sc, reservation, trains, prices);
                break;
            case 5:
                System.out.println("No changes were made.");
                return;
            default:
                System.out.println("Invalid option.");
                return;
        }

        System.out.println("\nUpdated reservation:");
        displayReservation(reservation, stations, routes, trains, passengers);
    }

    public static void changeTrain(Scanner sc, Reservation reservation, Route[] routes, Train[] trains, boolean changeDate) {
        Train current = findTrain(trains, reservation.train_id);
        Route route = findRoute(routes, current.route_id);
        int needed = reservation.seats.length;
        int offset = minutesFromStart(route, reservation.starting_station_id);

        if (changeDate) {
            System.out.println("\nTrains available on other days:");
        } else {
            System.out.println("\nTrains available on the same day (" + current.date + ") at other times:");
        }

        Train[] options = new Train[trains.length];
        int count = 0;
        for (Train t : trains) {
            if (t == null || t.train_id == current.train_id || t.route_id != current.route_id) {
                continue;
            }
            boolean sameDate = t.date.equals(current.date);
            if (changeDate && sameDate) {
                continue;
            }
            if (!changeDate && (!sameDate || t.departure_time.equals(current.departure_time))) {
                continue;
            }
            int free = countFreeSeats(t.free_seats);
            if (free < needed) {
                continue;
            }
            options[count] = t;
            count++;
            System.out.println(count + ". Date: " + t.date + " | Time: " + minutesToTime(timeToMinutes(t.departure_time) + offset) + " (Free seats: " + free + ")");
        }

        if (count == 0) {
            System.out.println("There are no other trains available for that change.");
            return;
        }

        System.out.print("Choose the new train number (0 to cancel): ");
        int choice = readInt(sc);
        if (choice < 1 || choice > count) {
            System.out.println("The change has been cancelled.");
            return;
        }
        Train newTrain = options[choice - 1];

        String[] newSeats = assignSeats(newTrain.free_seats, needed);
        if (newSeats == null) {
            System.out.println("There are not enough free seats on that train.");
            return;
        }
        setSeats(current.free_seats, reservation.seats, true);
        setSeats(newTrain.free_seats, newSeats, false);

        reservation.train_id = newTrain.train_id;
        reservation.travel_date_time = newTrain.date + " " + minutesToTime(timeToMinutes(newTrain.departure_time) + offset);
        reservation.seats = newSeats;

        System.out.println("Reservation updated! New travel date and time: " + reservation.travel_date_time);
        System.out.print("New assigned seats: ");
        for (int i = 0; i < newSeats.length; i++) {
            System.out.print(newSeats[i] + " ");
        }
        System.out.println();
    }

    public static void cancelReservation(Scanner sc, Station[] stations, Route[] routes, Train[] trains, Passenger[] passengers, Reservation[] reservations) {
        System.out.println("\n--- CANCEL RESERVATION ---");
        System.out.print("Enter the reservation code (e.g., ERR01): ");
        String code = sc.nextLine().trim();
        int index = findReservationIndex(reservations, code);
        if (index == -1) {
            System.out.println("No reservation was found with that code.");
            return;
        }
        Reservation reservation = reservations[index];
        displayReservation(reservation, stations, routes, trains, passengers);

        System.out.print("Are you sure you want to cancel this reservation? (yes/no): ");
        String answer = sc.nextLine().trim();
        while (!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no")) {
            System.out.print("Invalid answer, please try again (yes/no): ");
            answer = sc.nextLine().trim();
        }
        if (answer.equalsIgnoreCase("yes")) {
            Train train = findTrain(trains, reservation.train_id);
            setSeats(train.free_seats, reservation.seats, true);
            reservations[index] = null;
            System.out.println("Reservation cancelled.");
        } else {
            System.out.println("The reservation has not been cancelled.");
        }
    }

    public static void checkReservation(Scanner sc, Station[] stations, Route[] routes, Train[] trains, Passenger[] passengers, Reservation[] reservations) {
        System.out.println("\n--- CHECK RESERVATION ---");
        Passenger passenger = login(sc, passengers);
        if (passenger == null) {
            return;
        }

        int total = 0;
        for (Reservation r : reservations) {
            if (r != null && r.passenger_id == passenger.passenger_id) {
                total++;
            }
        }
        if (total == 0) {
            System.out.println("This passenger has no reservations.");
            return;
        }

        System.out.println("\nTrips still to be made:");
        boolean anyPending = false;
        for (Reservation r : reservations) {
            if (r != null && r.passenger_id == passenger.passenger_id && !isDone(r)) {
                displayReservation(r, stations, routes, trains, passengers);
                anyPending = true;
            }
        }
        if (!anyPending) {
            System.out.println("There are no pending trips.");
        }

        System.out.println("\nTrips already made:");
        int madeTrips = 0;
        double totalSpent = 0;
        for (Reservation r : reservations) {
            if (r != null && r.passenger_id == passenger.passenger_id && isDone(r)) {
                displayReservation(r, stations, routes, trains, passengers);
                madeTrips++;
                totalSpent += r.total_price;
            }
        }
        if (madeTrips == 0) {
            System.out.println("There are no trips made yet.");
        }

        System.out.println("\nNumber of trips made: " + madeTrips);
        System.out.println("Total money spent: " + round2(totalSpent) + " EUR");
    }

    public static void displayReservation(Reservation reservation, Station[] stations, Route[] routes, Train[] trains, Passenger[] passengers) {
        Train train = findTrain(trains, reservation.train_id);
        Route route = findRoute(routes, train.route_id);
        Passenger passenger = findPassenger(passengers, reservation.passenger_id);
        int duration = minutesFromStart(route, reservation.ending_station_id) - minutesFromStart(route, reservation.starting_station_id);
        int departure = timeToMinutes(reservation.travel_date_time.substring(6));

        System.out.println("\n--- RESERVATION INFORMATION ---");
        System.out.println("Code: " + reservation.reservation_code + " - Train: " + reservation.train_id);
        if (passenger != null) {
            System.out.println("Passenger: " + passenger.name + " " + passenger.surname);
        }
        System.out.println("Travel date: " + reservation.travel_date_time.substring(0, 5));
        System.out.println("From: " + getStationName(stations, reservation.starting_station_id) + " (" + minutesToTime(departure) + ")");
        System.out.println("To: " + getStationName(stations, reservation.ending_station_id) + " (" + minutesToTime(departure + duration) + ")");
        System.out.println("Duration: " + duration + " min");
        System.out.print("Seats: ");
        for (int i = 0; i < reservation.seats.length; i++) {
            System.out.print(reservation.seats[i] + " ");
        }
        System.out.println("\nTotal price: " + reservation.total_price + " EUR");
        System.out.println("-------------------------------");
    }

    public static boolean isDone(Reservation reservation) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd HH:mm:ss"));
        return reservation.travel_date_time.compareTo(now) < 0;
    }

    public static Passenger login(Scanner sc, Passenger[] passengers) {
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();
        for (Passenger p : passengers) {
            if (p != null && p.username.equals(username) && p.password.equals(password)) {
                return p;
            }
        }
        System.out.println("Incorrect username or password.");
        return null;
    }

    public static Passenger findPassenger(Passenger[] passengers, int passenger_id) {
        for (Passenger p : passengers) {
            if (p != null && p.passenger_id == passenger_id) {
                return p;
            }
        }
        return null;
    }

    public static String[] assignSeats(boolean[][] free, int quantity) {
        String[] labels = new String[quantity];

        if (quantity <= 4) {
            for (int i = 0; i < free.length; i++) {
                int consecutive = 0;
                for (int j = 0; j < 4; j++) {
                    if (free[i][j]) {
                        consecutive++;
                        if (consecutive == quantity) {
                            for (int k = 0; k < quantity; k++) {
                                labels[k] = seatLabel(i, j - quantity + 1 + k);
                            }
                            return labels;
                        }
                    } else {
                        consecutive = 0;
                    }
                }
            }
        }

        boolean[][] taken = new boolean[free.length][4];
        int n = 0;
        for (int i = 0; i < free.length && n < quantity; i++) {
            int freeInRow = 0;
            for (int j = 0; j < 4; j++) {
                if (free[i][j]) {
                    freeInRow++;
                }
            }
            int needed = quantity - n;
            int take;
            if (freeInRow == 0) {
                continue;
            } else if (freeInRow <= needed) {
                take = freeInRow;
            } else if (freeInRow - needed == 1) {
                take = 0;
            } else {
                take = needed;
            }
            for (int j = 0; j < 4 && take > 0; j++) {
                if (free[i][j]) {
                    taken[i][j] = true;
                    n++;
                    take--;
                }
            }
        }
        for (int i = 0; i < free.length && n < quantity; i++) {
            for (int j = 0; j < 4 && n < quantity; j++) {
                if (free[i][j] && !taken[i][j]) {
                    taken[i][j] = true;
                    n++;
                }
            }
        }
        if (n < quantity) {
            return null;
        }
        int index = 0;
        for (int i = 0; i < free.length; i++) {
            for (int j = 0; j < 4; j++) {
                if (taken[i][j]) {
                    labels[index] = seatLabel(i, j);
                    index++;
                }
            }
        }
        return labels;
    }

    public static String seatLabel(int row, int column) {
        return (row + 1) + "" + (char) ('A' + column);
    }

    public static void setSeats(boolean[][] free, String[] labels, boolean value) {
        for (int i = 0; i < labels.length; i++) {
            int[] position = parseSeat(labels[i].toUpperCase(), free.length);
            if (position != null) {
                free[position[0]][position[1]] = value;
            }
        }
    }

    public static int[] parseSeat(String code, int rows) {
        if (code.length() < 2 || code.length() > 4) {
            return null;
        }
        char letter = code.charAt(code.length() - 1);
        String number = code.substring(0, code.length() - 1);
        for (int i = 0; i < number.length(); i++) {
            if (!Character.isDigit(number.charAt(i))) {
                return null;
            }
        }
        int row = Integer.parseInt(number) - 1;
        int column = letter - 'A';
        if (row < 0 || row >= rows || column < 0 || column > 3) {
            return null;
        }
        return new int[]{row, column};
    }

    public static int countFreeSeats(boolean[][] free) {
        int count = 0;
        for (int i = 0; i < free.length; i++) {
            for (int j = 0; j < free[i].length; j++) {
                if (free[i][j]) {
                    count++;
                }
            }
        }
        return count;
    }

    public static Route findRoute(Route[] routes, int route_id) {
        for (Route r : routes) {
            if (r != null && r.route_id == route_id) {
                return r;
            }
        }
        return null;
    }

    public static Train findTrain(Train[] trains, int train_id) {
        for (Train t : trains) {
            if (t != null && t.train_id == train_id) {
                return t;
            }
        }
        return null;
    }

    public static int findReservationIndex(Reservation[] reservations, String code) {
        for (int i = 0; i < reservations.length; i++) {
            if (reservations[i] != null && reservations[i].reservation_code.equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    public static String getStationName(Station[] stations, int station_id) {
        for (Station s : stations) {
            if (s.station_id == station_id) {
                return s.name;
            }
        }
        return "Unknown";
    }

    public static int stationIndex(Route route, int station_id) {
        for (int i = 0; i < route.station_ids.length; i++) {
            if (route.station_ids[i] == station_id) {
                return i;
            }
        }
        return -1;
    }

    public static int minutesFromStart(Route route, int station_id) {
        int index = stationIndex(route, station_id);
        if (index < 0) {
            return -1;
        }
        int total = 0;
        for (int i = 0; i < index; i++) {
            total += route.times_between_stations[i];
        }
        return total;
    }

    public static void FillPrices(double[][] prices) {
        for (int i = 0; i < prices.length; i++) {
            for (int j = 0; j < prices[i].length; j++) {
                if (i == j) {
                    prices[i][j] = 0;
                } else {
                    prices[i][j] = 10 + 2.5 * Math.abs(i - j);
                }
            }
        }
    }

    public static boolean isValidDate(String date) {
        if (date.length() != 5 || date.charAt(2) != '/') {
            return false;
        }
        try {
            int month = Integer.parseInt(date.substring(0, 2));
            int day = Integer.parseInt(date.substring(3));
            int[] daysInMonth = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            return month >= 1 && month <= 12 && day >= 1 && day <= daysInMonth[month - 1];
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidTime(String time) {
        if (time.length() != 5 || time.charAt(2) != ':') {
            return false;
        }
        try {
            int hours = Integer.parseInt(time.substring(0, 2));
            int minutes = Integer.parseInt(time.substring(3));
            return hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static int timeToMinutes(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    public static String minutesToTime(int minutes) {
        minutes = minutes % 1440;
        return String.format("%02d:%02d:00", minutes / 60, minutes % 60);
    }

    public static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public static int readInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void DisplayMenu() {
        System.out.println("\n------------------------");
        System.out.println("\t\t  MENU");
        System.out.println("------------------------");
        System.out.println("1. Search for train.");
        System.out.println("2. Buy ticket.");
        System.out.println("3. Check Reservation");
        System.out.println("4. Modify reservation.");
        System.out.println("5. Cancel reservation.");
        System.out.println("6. Exit.");
        System.out.println("------------------------");
    }
}
