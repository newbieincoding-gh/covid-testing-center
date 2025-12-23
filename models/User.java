package covidtestingcenter.models;

import java.util.UUID;

public class User {
    UUID id;
    Coordinates coordinates;
    Boolean isTested;

    public User(Coordinates coords) {
        this.id = UUID.randomUUID();
        this.coordinates = coords;
        this.isTested = false;
    }
    
    public Coordinates getCoordinates() {
        return coordinates;
    }

    public UUID getId() {
        return id;
    }

    public void setIsTested(Boolean isTested) {
        this.isTested = isTested;
    }

    public Boolean getIsTested() {
        return isTested;
    }
}
