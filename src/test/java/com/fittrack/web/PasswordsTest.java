package com.fittrack.web;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PasswordsTest {
  // This checks both length limits and confirms that an eight-character password can be verified.
  @Test
  void acceptsEightCharactersAndKeepsTheUpperLimit() {
    String hash = Passwords.hash("test1234");
    assertTrue(Passwords.matches("test1234", hash));
    assertFalse(Passwords.matches("test1235", hash));
    assertThrows(IllegalArgumentException.class, () -> Passwords.hash("test123"));
    assertThrows(IllegalArgumentException.class, () -> Passwords.hash("x".repeat(201)));
    assertTrue(Passwords.matches("x".repeat(200), Passwords.hash("x".repeat(200))));
  }
}
