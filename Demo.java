import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DemoTest {

    private Demo demo;

    @BeforeEach
    void setUp() {
        // Initialize the Demo class before each test
        demo = new Demo();
    }

    @Test
    void testExampleMethod() {
        // Replace with actual method name and expected behavior
        int input = 5;
        int expected = 25; // Example expected result
        int actual = demo.exampleMethod(input);
        assertEquals(expected, actual, "exampleMethod should return the square of input");
    }

    @Test
    void testAnotherMethod() {
        // Replace with actual method name and expected behavior
        String input = "hello";
        String expected = "HELLO";
        String actual = demo.anotherMethod(input);
        assertEquals(expected, actual, "anotherMethod should convert input to uppercase");
    }

    @Test
    void testMethodHandlesEdgeCase() {
        // Edge case testing
        int input = 0;
        int expected = 0;
        int actual = demo.exampleMethod(input);
        assertEquals(expected, actual, "exampleMethod should handle 0 input correctly");
    }

    @Test
    void testMethodThrowsException() {
        // If a method should throw an exception for invalid input
        assertThrows(IllegalArgumentException.class, () -> {
            demo.methodThatThrowsException(null);
        }, "methodThatThrowsException should throw IllegalArgumentException for null input");
    }
}
