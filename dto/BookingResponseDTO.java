package covidtestingcenter.dto;

import java.util.Map;
import java.util.UUID;

public class BookingResponseDTO {
    Boolean isBooked;
    UUID testCenterId;
    Map<UUID, Integer> waitlistPosition;

    public BookingResponseDTO(Boolean isBooked, UUID testCenterId) {
        this.isBooked = isBooked;
        this.testCenterId = testCenterId;
    }

    public BookingResponseDTO(Boolean isBooked, Map<UUID, Integer> waitlistPosition) {
        this.isBooked = isBooked;
        this.waitlistPosition = waitlistPosition;
    }

    public Boolean getIsBooked() {
        return isBooked;
    }

    public UUID getTestCenterId() {
        return testCenterId;
    }

    public Map<UUID, Integer> getWaitlistPosition() {
        return waitlistPosition;
    }

    public String toString() {
        return "BookingResponseDTO{" + "isBooked=" + isBooked + ", testCenterId=" + testCenterId + ", waitlistPosition=" + waitlistPosition + '}';
    }
}
