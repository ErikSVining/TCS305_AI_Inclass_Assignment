package theatre;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class FileParserTest {

    @TempDir
    Path folder;

    private Theatre read(String... lines) throws IOException {
        Path file = folder.resolve("sales.txt");
        Files.write(file, java.util.List.of(lines));
        return new FileParser().readFile(file.toString());
    }

    @Test
    void readsTheatreNameAndMovieRows() throws IOException {
        var theatre = read("Theatre,Grand Cinema", "Movie,Dune,10,5,3", "Movie,Wicked,4,8,2");
        assertEquals("Grand Cinema", theatre.getName());
        assertEquals(32, theatre.getTotalTicketsSold());
        assertEquals(335.00, theatre.getTicketRevenue(), 0.001);
    }

    @ParameterizedTest
    @CsvSource({
        "Small Popcorn,5", "Medium Popcorn,6", "Large Popcorn,7", "Hotdog,3",
        "Pretzel,2.50", "Cheese Pretzel,3.25", "Soda,4"
    })
    void pricesEachConcession(String name, double price) throws IOException {
        var theatre = read("Theatre,Grand Cinema", "Concession," + name + ",2");
        assertEquals(2, theatre.getTotalConcessionsSold());
        assertEquals(2 * price, theatre.getConcessionRevenue(), 0.001);
    }

    @Test
    void ignoresSpacesAndBlankLines() throws IOException {
        var theatre = read("Theatre, Grand Cinema ", "", " Movie , Dune , 1, 0, 0 ");
        assertEquals("Grand Cinema", theatre.getName());
        assertEquals(12.00, theatre.getTicketRevenue(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "Movie,Dune,-1,5,3", "Movie,Dune,1.5,5,3", "Movie,Dune,ten,5,3", "Movie,Dune,10,5",
        "Movie,,10,5,3", "Concession,Nachos,1", "Concession,Soda,-1", "Concession,Soda",
        "Refund,Dune,1"
    })
    void rejectsBadRowAndNamesTheLine(String row) {
        var error = assertThrows(IllegalArgumentException.class,
                () -> read("Theatre,Grand Cinema", row));
        assertTrue(error.getMessage().contains("line 2"), error.getMessage());
    }
}
