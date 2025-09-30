package com.example.mathdemo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathServiceTest {

    private final MathService mathService = new MathService();

    @Test
    void testAdd() {
        assertEquals(5, mathService.add(2, 3));
        assertEquals(0, mathService.add(-2, 2));
    }

    @Test
    void testMultiply() {
        assertEquals(6, mathService.multiply(2, 3));
        assertEquals(0, mathService.multiply(5, 0));
    }
}

