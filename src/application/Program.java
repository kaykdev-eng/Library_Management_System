package application;

import model.entites.AbstractLoan;
import model.entites.BookLoan;
import model.entites.MagazineLoan;
import model.enums.MaterialType;
import model.exceptions.InvalidDateException;
import model.exceptions.LoanAlreadyExistsException;
import model.exceptions.LoanNotFoundException;
import model.repository.InMemoryLoanRepository;
import model.repository.LoanRepository;
import model.service.LoanService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        LoanRepository repository = new InMemoryLoanRepository();
        LoanService service = new LoanService(repository);
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int option = -1;

        do {
            try {
                showMenu();
                option = sc.nextInt();
                sc.nextLine();
                switch (option) {
                    case 1 :
                        registerBookLoan(sc, service);
                        break;
                    case 2 :
                        registerMagazine(sc, service);
                        break;
                    case 3 :
                        findId(sc, service);
                        break;
                    case 4 :
                        findAll(service);
                        break;
                    case 5 :
                        totalFines(service);
                        break;
                    case 6 :
                        importCSV(sc, service);
                        break;
                    case 0 :
                        System.out.println("Good Bye!");
                        break;
                    default :
                        throw new InputMismatchException("ERROR!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid option. Please choose a number between 0 and 6..");
                sc.nextLine();
            } catch (LoanAlreadyExistsException e ){
                System.out.println("Registration failed: " + e.getMessage());
            } catch (LoanNotFoundException e) {
                System.out.println("Loan not found: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Illegal argument: " + e.getMessage());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date: " + e.getMessage());
            } catch (InvalidDateException e) {
                System.out.println("ERROR: invalid format date " + e.getMessage());
            }
        } while (option != 0);

        sc.close();
    }

    public static void showMenu() {
        System.out.print(
                """
                ========= LIBRARY MANAGEMENT SYSTEM =========
                1 - Register Book Loan
                2 - Register Magazine Loan
                3 - Find loan by ID
                4 - List loans
                5 - Total fines
                6 - Import loans from CSV
                0 - Exit   \s
                
                Option:
               \s"""
        );
    }

    public static void registerBookLoan(Scanner sc, LoanService service) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Username: ");
        String userName = sc.nextLine();

        System.out.print("Due date (dd/MM/yyyy): ");
        LocalDate dueDate = LocalDate.parse(sc.nextLine(), fmt);

        System.out.print("Return date (dd/MM/yyyy): ");
        LocalDate returnDate = LocalDate.parse(sc.nextLine(), fmt);

        AbstractLoan bookLoan = new BookLoan(id, userName, MaterialType.BOOK, dueDate, returnDate);
        service.register(bookLoan);

        System.out.println("Loan registered successfully!");
    }

    public static void registerMagazine(Scanner sc, LoanService service) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Username: ");
        String userName = sc.nextLine();

        System.out.print("Due date (dd/MM/yyyy): ");
        LocalDate dueDate = LocalDate.parse(sc.nextLine(), fmt);

        System.out.print("Return date (dd/MM/yyyy): ");
        LocalDate returnDate = LocalDate.parse(sc.nextLine(), fmt);

        AbstractLoan magazineLoan = new MagazineLoan(id, userName, MaterialType.MAGAZINE, dueDate, returnDate);
        service.register(magazineLoan);

        System.out.println("Loan registered successfully!");
    }

    public static void findId(Scanner sc, LoanService service) {
        System.out.print("ID: ");
        AbstractLoan loan = service.findById(sc.nextInt());

        System.out.printf("""
        ID: %d
        User: %s
        Material: %s
        Due Date: %s
        Return Date: %s
        Fine: %s
        """,loan.getId(), loan.getUserName(), loan.getMaterialTitle(), loan.getDueDate(), loan.getReturnDate(), loan.formatLine()
        );

    }

    public static void findAll(LoanService service) {
        List<AbstractLoan> loans = service.findAllSorted();

        System.out.println("========= LOANS =========");
        for (AbstractLoan loan : loans ) {
            System.out.println("--------------------------");
            System.out.println(loan);
        }
    }

    public static void totalFines(LoanService service) {
        List<AbstractLoan> loans = service.findAllSorted();

        System.out.println("========= REPORT =========");
        System.out.printf("Total loans: %d\n", loans.size());
        System.out.printf("Total fines: R$ %.2f\n", service.totalFine());
    }

    public static void importCSV(Scanner sc, LoanService service) {
        System.out.print("PATH: ");
        String path = sc.nextLine();
        System.out.println("CSV imported successfully!");
        service.loadCSV(path);
    }
}
