import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class BodyTest {
    @Test
    public void testStoneEnergy() {
        assertEquals(100, new Stone("Камень", 2, 10).energy(), 0.0001);
    }

    @Test
    public void testCarEnergy() {
        // (1000 + 2 * 70) * 20 * 20 / 2 = 228000
        assertEquals(228000, new Car("Лада", 1000, 20, 2).energy(), 0.0001);
    }

    @Test
    public void testBallEnergy() {
        // 0.7 * 0.5 * 4 * 4 = 5.6
        assertEquals(5.6, new Ball("Мяч", 0.5, 4, 0.1).energy(), 0.0001);
    }

    @Test
    public void testCompareTo() {
        Body small = new Stone("Камень", 2, 10);   // 100
        Body big = new Car("Лада", 1000, 20, 2);   // 228000
        assertTrue(small.compareTo(big) < 0);
        assertTrue(big.compareTo(small) > 0);
        assertEquals(0, small.compareTo(new Stone("Другой", 2, 10)));
    }

    @Test
    public void testSort() {
        Body[] bodies = {
                new Car("Лада", 1000, 20, 2),
                new Stone("Камень", 2, 10),
                new Ball("Мяч", 0.5, 4, 0.1)
        };
        Arrays.sort(bodies);
        assertEquals("Мяч", bodies[0].getName());
        assertEquals("Камень", bodies[1].getName());
        assertEquals("Лада", bodies[2].getName());
    }

    @Test
    public void testWrongMass() {
        assertThrows(IllegalArgumentException.class, () -> new Stone("Камень", -1, 10));
    }
}
