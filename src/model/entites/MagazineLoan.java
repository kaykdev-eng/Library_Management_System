package model.entites;

import model.enums.MaterialType;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MagazineLoan extends AbstractLoan implements FineCalculator {

    public MagazineLoan(int id, String userName, MaterialType materialTitle, LocalDate dueDate, LocalDate returnDate) {
        super(id, userName, materialTitle, dueDate, returnDate);
    }

    @Override
    public double calculateFine() {
        long daysLate = ChronoUnit.DAYS.between(getDueDate(), getReturnDate());
        double fine = daysLate * 0.75;

        if(daysLate > 10) {
            fine += 10.0;
        }

        return fine;
    }
}
