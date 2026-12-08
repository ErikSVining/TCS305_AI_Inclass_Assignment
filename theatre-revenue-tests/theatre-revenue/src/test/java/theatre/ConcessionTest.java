package theatre;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConcessionTest {

    @Test
    void keepsItsDetails() {
        var item = new Concession("Pretzel", 2.50, 3);
        assertEquals("Pretzel", item.getName());
        assertEquals(2.50, item.getPrice(), 0.001);
        assertEquals(3, item.getQuantitySold());
    }

    @Test
    void revenueIsPriceTimesQuantity() {
        assertEquals(9.75, new Concession("Cheese Pretzel", 3.25, 3).getRevenue(), 0.001);
    }
}
