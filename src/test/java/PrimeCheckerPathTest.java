import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrimeCheckerPathTest {

    @Test
    void numberLessThanOrEqualToOneReturnsFalseImmediately() {
        assertFalse(PrimeChecker.isPrime(1));
    }

    @Test
    void primeNumberTwoSkipsTheLoopAndReturnsTrue() {
        assertTrue(PrimeChecker.isPrime(2));
    }

    @Test
    void evenCompositeNumberReturnsFalseAtFirstDivisor() {
        assertFalse(PrimeChecker.isPrime(4));
    }

    @Test
    void oddCompositeNumberReturnsFalseAtLaterDivisor() {
        assertFalse(PrimeChecker.isPrime(9));
    }

    @Test
    void primeNumberCompletesTheLoopAndReturnsTrue() {
        assertTrue(PrimeChecker.isPrime(7));
    }
}
