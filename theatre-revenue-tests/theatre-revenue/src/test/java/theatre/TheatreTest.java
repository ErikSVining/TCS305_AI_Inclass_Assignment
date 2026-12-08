package theatre;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class TheatreTest {

    private final Theatre theatre = new Theatre("Grand Cinema",
            List.of(new Ticket("Adult", 12.00, 10),
                    new Ticket("Child", 9.00, 5),
                    new Ticket("Senior", 10.00, 3)),
            List.of(new Concession("Soda", 4.00, 7),
                    new Concession("Pretzel", 2.50, 4)));

    @Test
    void keepsItsName() {
        assertEquals("Grand Cinema", theatre.getName());
    }

    @Test
    void countsItemsSold() {
        assertEquals(18, theatre.getTotalTicketsSold());
        assertEquals(11, theatre.getTotalConcessionsSold());
    }

    @Test
    void addsUpRevenue() {
        assertEquals(195.00, theatre.getTicketRevenue(), 0.001);
        assertEquals(38.00, theatre.getConcessionRevenue(), 0.001);
        assertEquals(233.00, theatre.getTotalRevenue(), 0.001);
    }

    @Test
    void dayWithNoSalesEarnsNothing() {
        var empty = new Theatre("Grand Cinema", List.of(), List.of());
        assertEquals(0, empty.getTotalTicketsSold());
        assertEquals(0, empty.getTotalConcessionsSold());
        assertEquals(0.00, empty.getTotalRevenue(), 0.001);
    }
}
