package covidtestingcenter.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import covidtestingcenter.models.Coordinates;
import covidtestingcenter.models.User;

public class UserService {
    private static List<User> users = new ArrayList<>();

    public static List<User> getUsers() {
        return users;
    }

    public static User getUserById(UUID id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst().get();
    }

    public static void createUser(Coordinates coordinates) {
        users.add(new User(coordinates));
    }
}
