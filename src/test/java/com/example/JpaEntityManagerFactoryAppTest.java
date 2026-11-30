package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class JpaEntityManagerFactoryAppTest {

    private final JpaEntityManagerFactoryApp app = new JpaEntityManagerFactoryApp();

    @Test
    void main() {
        JpaEntityManagerFactoryApp.main(null);
        assertNotNull(app);
    }
}