package sn.isi.dsbd.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class UserServiceTest {

    private final UserService userService = new UserService();

    @Test
    void welcomeAdmin_devraitRetournerLeMessageDeSucces() {
        String result = userService.welcomeAdmin("Cherif");
        assertEquals("Message envoyé avec succès à Cherif", result);
    }

    @Test
    void welcomeUser_devraitRetournerLeMessageDeSucces() {
        String result = userService.welcomeUser("Rokhaya");
        assertEquals("Message envoyé avec succès à Rokhaya", result);
    }

    @Test
    void getTax_devraitRetournerLeTauxAdmin() {
        double result = userService.getTax("admin");
        assertEquals(0.2, result);
    }

    @Test
    void getTax_devraitRetournerLeTauxParDefaut() {
        double result = userService.getTax("user");
        assertEquals(0.1, result);
    }
}
