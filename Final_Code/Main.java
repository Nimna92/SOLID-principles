public class Main {
    // ISP: this method depends only on the ability to pay a fine
    static void collectFine(FinePayer payer, double amount) {
        payer.payFine(amount);
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--check-dip")) {
            DipCheck.run();
            return;
        }

        Librarian librarian = new Librarian("Kamala");
        Member student = new Member("M1", "Nimal", "nimal@uwu.ac.lk", "STUDENT");
        Member staff = new Member("M2", "Sunil", "sunil@uwu.ac.lk", "STAFF");

        LoanableBook java = new LoanableBook("B1", "Clean Code");
        LoanableBook patterns = new LoanableBook("B2", "Design Patterns");
        Book atlas = new ReferenceBook("R1", "World Atlas");

        librarian.addBook(java);
        librarian.addBook(patterns);
        librarian.addBook(atlas);

        FineCalculator fineCalculator = new FineCalculator();

        fineCalculator.registerRule(new StudentFineRule());
        fineCalculator.registerRule(new StaffFineRule());

        LoanStore store = new LoanStore(new MySQLDatabase());
        LoanNotifier notifier = new LoanNotifier(new EmailSender());
        LoanService loanService = new LoanService(store, fineCalculator, notifier);
        loanService.issueBook(java, student);
        loanService.issueBook(patterns, staff);
        loanService.returnBook(java, 3);
        new LoanReport().print(store.getAll());

        System.out.println("\n--- OCP: new member type ---");
        fineCalculator.registerRule(new ExternalFineRule());
        Member external = new Member("M3", "Amal", "amal@gmail.com", "EXTERNAL");
        System.out.println("External fine for 3 days: Rs. "
                + fineCalculator.calculateFine(external, 3));

        System.out.println("\n--- LSP: every subtype works as a Book ---");
        for (Book book : new Book[] { java, atlas }) {
            System.out.println("Catalog: " + book.getTitle());
        }
        // loanService.issueBook(atlas, student);  // does not compile

        System.out.println("\n--- ISP: Interface Segregation Principle ---");

        student.searchBook("Clean Code");
        collectFine(student, 30);

        librarian.searchBook("Design Patterns");
        librarian.addBook(java);
        librarian.removeBook(java);

        System.out.println("ISP demonstration completed successfully.");
    }
}