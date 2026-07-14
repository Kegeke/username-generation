package io.github.kegeke.usergeneration.generator;

import io.github.kegeke.usergeneration.service.User;

import java.util.Random;

public class UserGenerator {

    private static final Random random = new Random();

    public static User generateRandomUser() {
        String firstName =
                NameDictionary.getFirstNames().get(random.nextInt(NameDictionary.getFirstNames().size()));

        String lastName =
                NameDictionary.getLastNames().get(random.nextInt(NameDictionary.getLastNames().size()));

        return new User(firstName, lastName);
    }
}
