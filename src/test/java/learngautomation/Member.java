package learngautomation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
private final String id;
private final String name;
private final List<String> borrowedIsbns=new ArrayList<>();
private static final int MAX_BORROWS=3;
public Member(String id,String name) {
	this.id=id;
	this.name=name; }

public String getId() { return id; }
public String getName() { return name; }
public List<String> getBorrowedIsbns() { return Collections.unmodifiableList(borrowedIsbns); }

boolean canBorrowMore() { return borrowedIsbns.size()<MAX_BORROWS; }

void addBorrow(String isbn) { borrowedIsbns.add(isbn); }
void removeBorrow(String isbn) { borrowedIsbns.remove(isbn); }

}

