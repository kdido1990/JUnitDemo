package learngautomation;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("LibraryService behavior")
class LibraryServiceTest {

    private LibraryService service;
    private Member alice;
    private Book book1, book2, book3, book4;

    @BeforeEach
    void setUp() {
        service = new LibraryService();
        alice = new Member("M1", "Alice");
        book1 = new Book("ISBN-1", "Clean Code");
        book2 = new Book("ISBN-2", "Effective Java");
        book3 = new Book("ISBN-3", "Refactoring");
        book4 = new Book("ISBN-4", "Design Patterns");

        service.addMember(alice);
        service.addBook(book1);
        service.addBook(book2);
        service.addBook(book3);
        service.addBook(book4);
    }

    @Test
    @DisplayName("Member can borrow a free book")
    void borrowSuccess() {
        boolean ok = service.borrow(alice.getId(), book1.getIsbn(), LocalDate.of(2025, 1, 1));
        assertAll(
            () -> assertTrue(ok),
            () -> assertTrue(service.getBook("ISBN-1").isBorrowed()),
            () -> assertEquals(LocalDate.of(2025, 1, 15), service.getDueDate("ISBN-1"))
        );
    }

    @Test
    @DisplayName("Cannot borrow an already borrowed book")
    void borrowAlreadyBorrowed() {
        service.borrow(alice.getId(), book1.getIsbn(), LocalDate.now());
        boolean second = service.borrow(alice.getId(), book1.getIsbn(), LocalDate.now());
        assertFalse(second);
    }

    @Test
    @DisplayName("Borrow limit: max 3 books per member")
    void borrowLimit() {
        assertTrue(service.borrow(alice.getId(), "ISBN-1", LocalDate.now()));
        assertTrue(service.borrow(alice.getId(), "ISBN-2", LocalDate.now()));
        assertTrue(service.borrow(alice.getId(), "ISBN-3", LocalDate.now()));
        boolean fourth = service.borrow(alice.getId(), "ISBN-4", LocalDate.now());
        assertFalse(fourth);
    }

    @Test
    @DisplayName("Return makes book available again")
    void returnBook() {
        service.borrow(alice.getId(), "ISBN-2", LocalDate.now());
        boolean returned = service.returnBook(alice.getId(), "ISBN-2");
        assertAll(
            () -> assertTrue(returned),
            () -> assertFalse(service.getBook("ISBN-2").isBorrowed()),
            () -> assertNull(service.getDueDate("ISBN-2"))
        );
    }

    @Nested
    @DisplayName("Overdue checks")
    class OverdueTests {
        @Test
        @DisplayName("Not overdue on due date")
        void notOverdueOnDueDate() {
            service.borrow(alice.getId(), "ISBN-3", LocalDate.of(2025, 1, 1));
            assertFalse(service.isOverdue("ISBN-3", LocalDate.of(2025, 1, 15)));
        }
        @Test
        @DisplayName("Overdue after due date")
        void overdueAfterDueDate() {
            service.borrow(alice.getId(), "ISBN-3", LocalDate.of(2025, 1, 1));
            assertTrue(service.isOverdue("ISBN-3", LocalDate.of(2025, 1, 16)));
        }
    }

    @ParameterizedTest(name = "Borrowing fails when memberId={0} or isbn={1} missing")
    @MethodSource("invalidInputs")
    void borrowInvalidInputs(String memberId, String isbn) {
        assertThrows(IllegalArgumentException.class,
            () -> service.borrow(memberId, isbn, LocalDate.now()));
    }

    static Stream<Arguments> invalidInputs() {
        return Stream.of(
            Arguments.of("UNKNOWN", "ISBN-1"),
            Arguments.of("M1", "UNKNOWN"),
            Arguments.of("UNKNOWN", "UNKNOWN")
        );
    }
}
