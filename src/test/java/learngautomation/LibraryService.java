package learngautomation;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class LibraryService {
    private final Map<String, Book> catalog = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final Map<String, LocalDate> dueDates = new HashMap<>();

    public void addBook(Book book) { catalog.put(book.getIsbn(), book); }
    public void addMember(Member member) { members.put(member.getId(), member); }

    public boolean borrow(String memberId, String isbn, LocalDate borrowDate) {
        Member m = members.get(memberId);
        Book b = catalog.get(isbn);
        if (m == null || b == null) throw new IllegalArgumentException("Member or Book not found");
        if (b.isBorrowed()) return false;
        if (!m.canBorrowMore()) return false;

        b.markBorrowed();
        m.addBorrow(isbn);
        dueDates.put(isbn, borrowDate.plusDays(14));
        return true;
    }

    public boolean returnBook(String memberId, String isbn) {
        Member m = members.get(memberId);
        Book b = catalog.get(isbn);
        if (m == null || b == null) throw new IllegalArgumentException("Member or Book not found");
        if (!b.isBorrowed()) return false;

        b.markReturned();
        m.removeBorrow(isbn);
        dueDates.remove(isbn);
        return true;
    }

    public boolean isOverdue(String isbn, LocalDate today) {
        LocalDate due = dueDates.get(isbn);
        return due != null && today.isAfter(due);
    }

    public Book getBook(String isbn) { return catalog.get(isbn); }
    public Member getMember(String id) { return members.get(id); }
    public LocalDate getDueDate(String isbn) { return dueDates.get(isbn); }
}
