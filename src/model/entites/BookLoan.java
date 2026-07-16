package model.entites;

import model.enums.MaterialType;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookLoan extends AbstractLoan implements FineCalculator {

    public BookLoan(int id, String userName, MaterialType materialTitle, LocalDate dueDate, LocalDate returnDate) {
        super(id, userName, materialTitle, dueDate, returnDate);
    }

    @Override
    public double calculateFine() {
        long daysLate = ChronoUnit.DAYS.between(getDueDate(), getReturnDate());
        if(daysLate <= 7) {
            return 0.0;
        }
        return (daysLate -7 ) * 2.0;
    }

}
