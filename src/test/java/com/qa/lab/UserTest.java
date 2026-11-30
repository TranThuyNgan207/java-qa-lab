package com.qa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class UserTest {

    @Test
    void shouldCreateUser_WhenAllFieldsAreValid() {
        User user = new User("Nguyen Van A", "a@example.com", 20);
        assertEquals("Nguyen Van A", user.getName());
        assertEquals("a@example.com", user.getEmail());
        assertEquals(20, user.getAge());
    }

    @Test
    void shouldThrowException_WhenNameIsNullOrBlank() {
        assertThrows(IllegalArgumentException.class, () -> new User(null, "a@example.com", 20));
        assertThrows(IllegalArgumentException.class, () -> new User("   ", "a@example.com", 20));
    }

    @Test
    void shouldThrowException_WhenEmailIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new User("Nguyen Van A", null, 20));
        assertThrows(IllegalArgumentException.class, () -> new User("Nguyen Van A", "invalid-email", 20));
    }

    @Test
    void shouldThrowException_WhenAgeIsNegativeOrOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new User("Nguyen Van A", "a@example.com", -1));
        assertThrows(IllegalArgumentException.class, () -> new User("Nguyen Van A", "a@example.com", 121));
    }

    @Test
    void shouldThrowException_WhenSetterReceivesInvalidValue() {
        User user = new User("Nguyen Van A", "a@example.com", 20);
        assertThrows(IllegalArgumentException.class, () -> user.setAge(-5));
        assertThrows(IllegalArgumentException.class, () -> user.setEmail("no-at-sign.com"));
        assertThrows(IllegalArgumentException.class, () -> user.setName(""));
    }
}