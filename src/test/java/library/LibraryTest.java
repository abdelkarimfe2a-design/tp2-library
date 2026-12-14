package library;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LibraryTest {

    private static final String ISBN = "978-0-00-000001-1";
    private static final LocalDate DAY =
            LocalDate.of(2026, 10, 1);

    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();

        library.addBook(
            new Book(ISBN, "Software Engineering", 2016)
        );

        library.addCopy(ISBN, "C-001");

        library.registerMember(
            new Member("M-01", "First member")
        );
    }

    @Test
    void lendingMakesTheCopyUnavailable() {
        Loan loan = library.lend("M-01", "C-001", DAY);

        assertFalse(library.findCopy("C-001").isAvailable());

        assertEquals(
            DAY.plusDays(14),
            loan.getDueDate()
        );
    }

    @Test
    void searchByTitleIgnoresCase() {
        assertEquals(
            1,
            library.searchByTitle("software").size()
        );

        assertEquals(
            "Software Engineering",
            library.searchByTitle("SOFTWARE")
                .get(0)
                .getTitle()
        );
    }

    @Test
    void searchByTitleReturnsEmptyListWhenNotFound() {
        assertTrue(
            library.searchByTitle("Database").isEmpty()
        );
    }
}