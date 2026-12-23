package data;

import com.github.javafaker.Faker;

public class TestData {
    static Faker faker = new Faker();

    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    public static final String NAME = faker.name().firstName();
    public static final String EMAIL = faker.name().lastName().toLowerCase() + System.currentTimeMillis() + "@ya.ru";
    public static final String PASSWORD = faker.regexify("[0-9]{6}");
    public static final String INCORRECT_SHORT_PASSWORD = faker.regexify("[0-9]{5}");

}

