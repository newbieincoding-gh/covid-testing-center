package covidtestingcenter;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import covidtestingcenter.dto.BookingResponseDTO;
import covidtestingcenter.models.Coordinates;
import covidtestingcenter.models.TestCenter;
import covidtestingcenter.models.User;
import covidtestingcenter.service.TestCenterManger;
import covidtestingcenter.service.UserService;
import covidtestingcenter.strategy.EuclideanDistanceTestCenterSortStrategy;
import covidtestingcenter.strategy.TestCenterSortStrategy;

public class CovidTestCenterApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter nearest test center threshold count: ");
        Integer nearestTestCenterThreshold = scanner.nextInt();

        System.out.println("Enter number of test centers: ");
        Integer numberOfTestCenters = scanner.nextInt();

        List<TestCenter> testCenters = new ArrayList<>();
        for (int i = 0; i < numberOfTestCenters; ++i) {
            System.out.println("Enter test center coordinates: ");
            Integer x = scanner.nextInt();
            Integer y = scanner.nextInt();

            System.out.println("Enter number of kits available: ");
            Integer kitsAvailable = scanner.nextInt();

            testCenters.add(new TestCenter(new Coordinates(x, y), kitsAvailable));
        }

        System.out.println("Added test centers with IDs: ");
        for (TestCenter center : testCenters) {
            System.out.println(center.getId());
        }

        System.out.println("Enter number of users: ");
        Integer numberOfUsers = scanner.nextInt();

        for (int i = 0; i < numberOfUsers; ++i) {
            System.out.println("Enter user coordinates: ");
            Integer x = scanner.nextInt();
            Integer y = scanner.nextInt();

            UserService.createUser(new Coordinates(x, y));
        }

        System.out.println("Added users with IDs: ");
        for (User user : UserService.getUsers()) {
            System.out.println(user.getId());
        }

        TestCenterSortStrategy sortStrategy = new EuclideanDistanceTestCenterSortStrategy();
        TestCenterManger testCenterManger = new TestCenterManger(testCenters, sortStrategy, nearestTestCenterThreshold);

        while (true) {
            try {

                System.out.println("Enter option: ");
                System.out.println("1. Book test center");
                System.out.println("2. Add kit");
                Integer option = scanner.nextInt();

                if (option == 1) {
                    System.out.println("Enter user ID: ");
                    UUID userId = UUID.fromString(scanner.next());

                    User user = UserService.getUserById(userId);

                    BookingResponseDTO bookingResponse = testCenterManger.bookTestCenter(user);
                    System.out.println(bookingResponse.toString());
                    if (bookingResponse.getIsBooked()) {
                        System.out.println("Test center booked successfully");
                    } else {
                        System.out.println("Test center not booked");
                    }
                } else if (option == 2) {
                    System.out.println("Enter test center id: ");
                    UUID testCenterId = UUID.fromString(scanner.next());
                    User user = testCenterManger.addKit(testCenterId);
                    if (user != null) {
                        System.out.println("Assigned kit to waitlisted user: " + user.getId());
                    } else {
                        System.out.println("Kit added.");
                    }
                }
            } catch (Exception e) {
                System.out.println("Exception: " + e);
            }
        }
    }
}
