package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class DateTimeEntityAppTest {

    private final DateTimeEntityApp app = new DateTimeEntityApp();

    @Test
    void main() {
        DateTimeEntityApp.main(null);
        assertNotNull(app);
    }
}