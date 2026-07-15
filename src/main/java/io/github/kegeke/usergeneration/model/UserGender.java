package io.github.kegeke.usergeneration.model;

public enum UserGender {

    MALE(1),
    FEMALE(2),
    MIXED(3);

    // Не нравится вариант названия переменной
    private final int code;

    UserGender(int code) {
        this.code = code;
    }

    public static UserGender fromCode(int code) {
        for (UserGender gender : values()) {
            if (gender.code == code) return gender;
        }

        return MIXED;
    }
}
