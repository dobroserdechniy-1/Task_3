package utils;

import model.User;

import java.util.UUID;

public class DataGenerator {
    public static User generateRandomUser() {
        String email = "user_" + UUID.randomUUID() + "@test.com";
        String password = "password_" + UUID.randomUUID().toString().substring(0, 8);
        String name = "User_" + UUID.randomUUID().toString().substring(0, 5);
        return new User(email, password, name);
    }

    public static String generateEmail() {
        return "user_" + UUID.randomUUID() + "@test.com";
    }

    public static String generateName() {
        return "User_" + UUID.randomUUID().toString().substring(0, 5);
    }

    public static String generateInvalidPassword() {
        return "123";
    }
}