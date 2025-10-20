import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathTest{

    @Test
    void add() {
        assertEquals(6,Math.add(5,1));
    }

    @Test
    void sub() {
        assertEquals(2,Math.sub(4,2));
    }

    @Test
    void multiply() {
        assertEquals(3,Math.multiply(3,1));
    }
    @Test
    void divide() {
        assertEquals(5,Math.divide(10,2));
    }
}
