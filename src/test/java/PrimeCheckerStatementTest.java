import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrimeCheckerStatementTest {

    @Test
    void numberLessThanOrEqualToOneIsNotPrime() {
        assertFalse(PrimeChecker.isPrime(1));
    }

    @Test
    void compositeNumberHasDivisor() {
        assertFalse(PrimeChecker.isPrime(4));
    }

    @Test
    void primeNumberReturnsTrue() {
        assertTrue(PrimeChecker.isPrime(2));
    }
}
