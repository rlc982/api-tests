package com.testhing.api.tests.config;                          // pachetul = folderul

import org.junit.jupiter.api.Test;                              // adnotarea @Test
import static org.junit.jupiter.api.Assertions.assertThrows;    // import static → chem assertThrows direct

import com.testhing.api.config.Config;                          // clasa pe care o testez

public class ConfigTest {

    @Test
    void get_missingKey_throwsIllegalStateException() {
        assertThrows(
            IllegalStateException.class,            // arg 1: excepția pe care o AȘTEPT
            () -> Config.get("cheie-inexistenta")   // arg 2: codul care ar trebui să arunce (lambda)
        );
    }
}