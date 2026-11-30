package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class JpaPersistenceXmlAppTest {

    private final JpaPersistenceXmlApp app = new JpaPersistenceXmlApp();

    @Test
    void main() {
        JpaPersistenceXmlApp.main(null);
        assertNotNull(app);
    }
}