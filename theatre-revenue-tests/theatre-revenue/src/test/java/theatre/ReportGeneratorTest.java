package theatre;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReportGeneratorTest {

    @Test
    void reportShowsNameCountsAndRevenue() {
        var theatre = new Theatre("Grand Cinema",
                List.of(new Ticket("Adult", 12.00, 10),
                        new Ticket("Child", 9.00, 5),
                        new Ticket("Senior", 10.00, 3)),
                List.of(new Concession("Soda", 4.00, 7),
                        new Concession("Pretzel", 2.50, 4)));

        String report = new ReportGenerator().generateReport(theatre);

        for (String expected : List.of("Grand Cinema", "18", "11", "195.00", "38.00", "233.00")) {
            assertTrue(report.contains(expected), "missing " + expected + " in:\n" + report);
        }
    }
}
