package interview;

import java.io.*;
import java.util.*;

interface IBookingService {
    boolean startBookingProcess(int eventId, int userId);
    BookingConclusion confirmBookingStatus(int eventId, int userId, boolean bookingSuccessful);
}

interface IRepo {
    void registerEventInAuditorium(int auditoriumNumber, int eventId, int capacity);
    Auditorium getAuditoriumDetailsForEvent(int eventId);
    int getNumberOfSeatsBooksOrUnderBookingForEvent(int eventId);
    void addUnderBooking(int eventId, int userId);
    void removeUnderBooking(int eventId, int userId);
    void addSuccessfulBooking(int eventId, int userId);
}

class BookingConclusion {
    boolean isSuccessful;
    int auditoriumNumber;

    BookingConclusion(boolean isSuccessful, int auditoriumNumber) {
        this.isSuccessful = isSuccessful;
        this.auditoriumNumber = auditoriumNumber;
    }
}

class Auditorium {
    int auditoriumNumber;
    int eventId;
    int capacity;

    Auditorium(int auditoriumNumber, int eventId, int capacity) {
        this.auditoriumNumber = auditoriumNumber;
        this.eventId = eventId;
        this.capacity = capacity;
    }

    public int getEventId() {
        return eventId;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAuditoriumNumber() {
        return auditoriumNumber;
    }
}

class BookingService implements IBookingService {

    private final IRepo repo;

    public BookingService(IRepo repo) {
        this.repo = repo;
    }

    @Override
    public boolean startBookingProcess(int eventId, int userId) {

        Auditorium auditorium = repo.getAuditoriumDetailsForEvent(eventId);

        int occupiedSeats =
                repo.getNumberOfSeatsBooksOrUnderBookingForEvent(eventId);

        if (occupiedSeats >= auditorium.getCapacity()) {
            return false;
        }

        repo.addUnderBooking(eventId, userId);
        return true;
    }

    @Override
    public BookingConclusion confirmBookingStatus(
            int eventId,
            int userId,
            boolean bookingSuccessful) {

        Auditorium auditorium =
                repo.getAuditoriumDetailsForEvent(eventId);

        repo.removeUnderBooking(eventId, userId);

        if (bookingSuccessful) {
            repo.addSuccessfulBooking(eventId, userId);
        }

        return new BookingConclusion(
                bookingSuccessful,
                auditorium.getAuditoriumNumber());
    }
}

class Repo implements IRepo {

    private final Map<Integer, Auditorium> auditoriums = new HashMap<>();

    private final Map<Integer, Set<Integer>> underBookings =
            new HashMap<>();

    private final Map<Integer, Set<Integer>> successfulBookings =
            new HashMap<>();

    @Override
    public void registerEventInAuditorium(
            int auditoriumNumber,
            int eventId,
            int capacity) {

        auditoriums.put(
                eventId,
                new Auditorium(auditoriumNumber, eventId, capacity));
    }

    @Override
    public Auditorium getAuditoriumDetailsForEvent(int eventId) {
        return auditoriums.get(eventId);
    }

    @Override
    public int getNumberOfSeatsBooksOrUnderBookingForEvent(int eventId) {

        int successful =
                successfulBookings
                        .getOrDefault(eventId, Collections.emptySet())
                        .size();

        int under =
                underBookings
                        .getOrDefault(eventId, Collections.emptySet())
                        .size();

        return successful + under;
    }

    @Override
    public void addUnderBooking(int eventId, int userId) {
        underBookings
                .computeIfAbsent(eventId, k -> new HashSet<>())
                .add(userId);
    }

    @Override
    public void removeUnderBooking(int eventId, int userId) {
        Set<Integer> users = underBookings.get(eventId);

        if (users != null) {
            users.remove(userId);
        }
    }

    @Override
    public void addSuccessfulBooking(int eventId, int userId) {
        successfulBookings
                .computeIfAbsent(eventId, k -> new HashSet<>())
                .add(userId);
    }
}

public class Solution {

    public static void main(String[] args) throws IOException {

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        PrintWriter out =
                new PrintWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] inp;

        int totalNumberOfAuditoriums =
                Integer.parseInt(br.readLine().trim());

        int[] capacityOfAuditorium =
                new int[totalNumberOfAuditoriums];

        int[] eventIdInAuditorium =
                new int[totalNumberOfAuditoriums];

        inp = br.readLine().split(" ");

        for (int i = 0; i < totalNumberOfAuditoriums; i++) {
            eventIdInAuditorium[i] = Integer.parseInt(inp[i]);
        }

        inp = br.readLine().split(" ");

        for (int i = 0; i < totalNumberOfAuditoriums; i++) {
            capacityOfAuditorium[i] = Integer.parseInt(inp[i]);
        }

        IRepo repo = new Repo();

        for (int i = 0; i < totalNumberOfAuditoriums; i++) {
            repo.registerEventInAuditorium(
                    i,
                    eventIdInAuditorium[i],
                    capacityOfAuditorium[i]);
        }

        IBookingService bookingService =
                new BookingService(repo);

        int totalNumberOfRequests =
                Integer.parseInt(br.readLine().trim());

        for (int requestNumber = 1;
             requestNumber <= totalNumberOfRequests;
             requestNumber++) {

            inp = br.readLine().split(" ");

            String query = inp[0];

            int eventId;
            int userId;

            switch (query) {

                case "startBookingProcess":

                    eventId = Integer.parseInt(inp[1]);
                    userId = Integer.parseInt(inp[2]);

                    boolean didStartBookingProcess =
                            bookingService.startBookingProcess(
                                    eventId,
                                    userId);

                    out.println(didStartBookingProcess);
                    break;

                case "confirmBookingStatus":

                    eventId = Integer.parseInt(inp[1]);
                    userId = Integer.parseInt(inp[2]);

                    boolean isSuccessfulBooking =
                            Boolean.parseBoolean(inp[3]);

                    BookingConclusion bookingConclusion =
                            bookingService.confirmBookingStatus(
                                    eventId,
                                    userId,
                                    isSuccessfulBooking);

                    out.println(
                            (bookingConclusion.isSuccessful
                                    ? "successful"
                                    : "failed")
                                    + " "
                                    + bookingConclusion.auditoriumNumber);

                    break;
            }
        }

        out.flush();
        out.close();
    }
}