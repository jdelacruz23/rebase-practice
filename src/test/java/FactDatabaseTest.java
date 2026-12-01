import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FactDatabaseTest {

    @Test
    void countFactsCountsEveryFact() throws Exception {
        FactDatabase database = new FactDatabase(TestDatabases.create());

        assertEquals(10, database.countFacts());
    }
}
