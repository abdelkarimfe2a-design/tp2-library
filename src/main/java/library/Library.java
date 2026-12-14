package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Copy> copies = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addCopy(String isbn, String inventoryNumber) {

        Book book = null;

        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                book = b;
                break;
            }
        }

        if (book == null) {
            throw new IllegalArgumentException("Unknown ISBN");
        }

        copies.add(new Copy(inventoryNumber, book));
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public Copy findCopy(String inventoryNumber) {

        for (Copy copy : copies) {
            if (copy.getInventoryNumber().equals(inventoryNumber)) {
                return copy;
            }
        }

        return null;
    }

    public Loan lend(String memberNumber,
                     String inventoryNumber,
                     LocalDate today) {

        Member member = null;

        for (Member m : members) {
            if (m.getNumber().equals(memberNumber)) {
                member = m;
                break;
            }
        }

        if (member == null) {
            throw new IllegalArgumentException("Unknown member");
        }

        Copy copy = findCopy(inventoryNumber);

        if (copy == null) {
            throw new IllegalArgumentException("Unknown copy");
        }

        if (!copy.isAvailable()) {
            throw new IllegalStateException("Copy is not available");
        }

        int activeLoans = 0;

        for (Loan loan : loans) {
            if (loan.getMember().getNumber().equals(memberNumber)
                    && loan.isOpen()) {
                activeLoans++;
            }
        }

        if (activeLoans >= 5) {
            throw new IllegalStateException(
                "Member cannot have more than 5 active loans"
            );
        }

        Loan loan = new Loan(member, copy, today);

        loans.add(loan);
        copy.setAvailable(false);

        return loan;
    }

    public void returnCopy(String inventoryNumber, LocalDate today) {

        Copy copy = findCopy(inventoryNumber);

        if (copy == null) {
            throw new IllegalArgumentException("Unknown copy");
        }

        for (Loan loan : loans) {

            if (loan.getCopy() == copy && loan.isOpen()) {
                loan.setReturnDate(today);
                copy.setAvailable(true);
                return;
            }
        }

        throw new IllegalStateException("No active loan for this copy");
    }

    public List<Book> searchByTitle(String keyword) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }
}