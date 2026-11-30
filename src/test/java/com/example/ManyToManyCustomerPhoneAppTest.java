package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ManyToManyCustomerPhoneAppTest {
    private final ManyToManyCustomerPhoneApp app = new ManyToManyCustomerPhoneApp();

    @Test
    void main() {
        ManyToManyCustomerPhoneApp.main(null);
        assertNotNull(app);
    }
}