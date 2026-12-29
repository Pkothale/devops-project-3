import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(30, App.add(20, 10));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, App.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(200, App.multiply(20, 10));
    }
}
