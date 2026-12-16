package com.revature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    public void testCreateMessage() {
        Assertions.assertEquals("Hello World!", App.createMessage());
    }
}
