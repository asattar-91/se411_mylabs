package edu.psu.se411;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import edu.psu.se411.model.Stack;
import java.util.NoSuchElementException;

public class StackTest {

    private Stack stacktest;

    @BeforeEach
    void setUp() {
        stacktest = new Stack();
    }

    @Test
    @DisplayName("Push push pop should return the latest pushed element")
    void testPushPop() {
        stacktest.push("Z");
        stacktest.push("A");

        assertEquals("A", stacktest.pop());
    }


    @Test
    public void pop_empty_stack() {
    NoSuchElementException thrown =
    assertThrows(NoSuchElementException.class,
    () -> stacktest.pop(),
    "Expected pop from empty Stack to throw, but it didn't");
    
    assertTrue(thrown.getMessage().equals("Stack is empty, cannot pop"));
    }
    
    @Test
    @DisplayName("Elements should be popped in reverse order")
    void test_pop() {
        stacktest.push("A");
        stacktest.push("B");
        stacktest.push("C");

        assertEquals("C", stacktest.pop());
        assertEquals("B", stacktest.pop());
        assertEquals("A", stacktest.pop());
    }
}