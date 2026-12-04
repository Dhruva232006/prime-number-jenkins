package com.prime.prime_number_jenkins;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimeNumberTest {

    private final PrimeNumber p = new PrimeNumber();

    @Test
    public void testPrimeNumber() {
        assertTrue(p.isPrime(7));
    }

    @Test
    public void testNotPrimeNumber() {
        assertFalse(p.isPrime(10));
    }

    @Test
    public void testOneIsNotPrime() {
        assertFalse(p.isPrime(1));
    }
}