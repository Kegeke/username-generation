package io.github.kegeke.usergeneration.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class User {

    private String firstName;
    private String lastName;

    @Override
    public String toString() {
        return "%s;%s".formatted(firstName, lastName);
    }
}
