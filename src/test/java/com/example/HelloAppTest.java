
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloAppTest {

    @Test
    void additionShouldReturnCorrectResult() {

        int result = 10 + 20;

        assertEquals(30, result);
    }
}
