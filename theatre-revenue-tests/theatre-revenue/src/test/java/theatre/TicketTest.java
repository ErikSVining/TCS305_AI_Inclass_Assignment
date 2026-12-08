package theatre;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TicketTest {

    @Test
    void keepsItsDetails() {
        var ticket = new Ticket("Adult", 12.00, 10);
        assertEquals("Adult", ticket.getType());
        assertEquals(12.00, ticket.getPrice(), 0.001);
        assertEquals(10, ticket.getQuantitySold());
    }

    @Test
    void revenueIsPriceTimesQuantity() {
        assertEquals(120.00, new Ticket("Adult", 12.00, 10).getRevenue(), 0.001);
    }
}
