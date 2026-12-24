public class Main {
    public static void main(String[] args) {
        Librarian librarian = new Librarian("Kamala");
        Member student = new Member("M1", "Nimal", "nimal@uwu.ac.lk", "STUDENT");
        Member staff = new Member("M2", "Sunil", "sunil@uwu.ac.lk", "STAFF");

        Book java = new Book("B1", "Clean Code");
        Book patterns = new Book("B2", "Design Patterns");
        Book atlas = new ReferenceBook("R1", "World Atlas");

        librarian.addBook(java);
        librarian.addBook(patterns);
        librarian.addBook(atlas);

        FineCalculator fineCalculator = new FineCalculator();

        fineCalculator.registerRule(new StudentFineRule());
        fineCalculator.registerRule(new StaffFineRule());

        LoanService loanService = new LoanService(fineCalculator);
        loanService.issueBook(java, student);
        loanService.issueBook(patterns, staff);
        loanService.returnBook(java, 3);
        new LoanReport().print(loanService.getStore());

        System.out.println("\n--- OCP: new member type ---");
        fineCalculator.registerRule(new ExternalFineRule());
        Member external = new Member("M3", "Amal", "amal@gmail.com", "EXTERNAL");
        System.out.println("External fine for 3 days: Rs. "
                + fineCalculator.calculateFine(external, 3));

        System.out.println("\n--- Problem 1: LSP ---");
        try {
            loanService.issueBook(atlas, student);
        } catch (UnsupportedOperationException e) {
            System.out.println("Crash avoided: " + e.getMessage());
        }

        System.out.println("\n--- Problem 2: ISP ---");
        try {
            student.addBook(java);
        } catch (UnsupportedOperationException e) {
            System.out.println("Crash avoided: " + e.getMessage());
        }
    }
}
