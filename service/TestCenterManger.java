package covidtestingcenter.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import covidtestingcenter.dto.BookingResponseDTO;
import covidtestingcenter.models.TestCenter;
import covidtestingcenter.models.User;
import covidtestingcenter.strategy.TestCenterSortStrategy;

public class TestCenterManger {
    Map<UUID, List<TestCenter>> userToWaitlistCenter;
    TestCenterSortStrategy testCenterSortStrategy;
    Integer nearestTestCenterThreshold;
    List<TestCenter> testCenters;

    public TestCenterManger(List<TestCenter> testCenters, TestCenterSortStrategy testCenterSortStrategy,
            Integer nearestTestCenterThreshold) {
        this.testCenters = testCenters;
        this.testCenterSortStrategy = testCenterSortStrategy;
        this.nearestTestCenterThreshold = nearestTestCenterThreshold;
        this.userToWaitlistCenter = new HashMap<>();
    }

    public BookingResponseDTO bookTestCenter(User user) {
        if (user.getIsTested()) {
            throw new RuntimeException("User already tested");
        }
        List<TestCenter> sortedTestCenters = testCenterSortStrategy.sort(user.getCoordinates(), testCenters);

        TestCenter bookedCenter = attemptBooking(user, sortedTestCenters);
        if (bookedCenter != null) {
            notifyUserTested(user);
            return new BookingResponseDTO(true, bookedCenter.getId());
        }

        Map<UUID, Integer> waitlistPosition = new HashMap<>();
        for (TestCenter center : userToWaitlistCenter.getOrDefault(user.getId(), new ArrayList<>())) {
            waitlistPosition.put(center.getId(), getUserWaitlist(user, center));
        }

        return new BookingResponseDTO(false, waitlistPosition);
    }

    private TestCenter attemptBooking(User user, List<TestCenter> sortedTestCenters) {
        for (int i = 0; i < Math.min(sortedTestCenters.size(), nearestTestCenterThreshold); ++i) {
            TestCenter testCenter = sortedTestCenters.get(i);
            if (testCenter.getKitsAvailable() > 0) {
                user.setIsTested(true);
                testCenter.setKitsAvailable(testCenter.getKitsAvailable() - 1);
                return testCenter;
            } else {
                testCenter.addUserToWaitlist(user);
                List<TestCenter> waitlistCenterForUser = userToWaitlistCenter.getOrDefault(user.getId(),
                        new ArrayList<>());
                waitlistCenterForUser.add(testCenter);
                userToWaitlistCenter.put(user.getId(), waitlistCenterForUser);
            }
        }
        return null;
    }

    public void notifyUserTested(User user) {
        List<TestCenter> waitlistCenters = userToWaitlistCenter.getOrDefault(user.getId(), new ArrayList<>());
        for (TestCenter center : waitlistCenters) {
            center.removeUserFromWaitlist(user);
        }
        userToWaitlistCenter.remove(user.getId());
    }

    public Integer getUserWaitlist(User user, TestCenter testCenter) {
        return testCenter.getWaitlist().indexOf(user) + 1;
    }

    public User addKit(UUID id) {
        TestCenter testCenter = testCenters.stream().filter(center -> center.getId().equals(id)).findFirst().get();

        if (testCenter.getKitsAvailable() > 0 || testCenter.getWaitlist().isEmpty()) {
            testCenter.setKitsAvailable(testCenter.getKitsAvailable() + 1);
            return null;
        }

        User user = testCenter.getWaitlist().get(0);
        user.setIsTested(true);
        notifyUserTested(user);

        return user;
    }

}
