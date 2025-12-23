package covidtestingcenter.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TestCenter {
    UUID id;
    Coordinates coordinates;
    Integer kitsAvailable;
    List<User> waitlist;

    public TestCenter(Coordinates coords, Integer kitsAvailable) {
        this.id = UUID.randomUUID();
        this.coordinates = coords;
        this.kitsAvailable = kitsAvailable;
        waitlist = new ArrayList<>();
    }
    
    public void addUserToWaitlist(User user) {
        waitlist.add(user);
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public Integer getKitsAvailable() {
        return kitsAvailable;
    }

    public void setKitsAvailable(Integer kitsAvailable) {
        this.kitsAvailable = kitsAvailable;
    }

    public UUID getId() {
        return id;
    }

    public void removeUserFromWaitlist(User user) {
        waitlist.remove(user);
    }

    public List<User> getWaitlist() {
        return waitlist;
    }
}
