package model.entites;

import model.enums.MaterialType;
import model.exceptions.InvalidDateException;

import java.time.LocalDate;
import java.util.InputMismatchException;

public abstract class AbstractLoan implements Comparable<AbstractLoan>, FineCalculator {
    private int id;
    private String userName;
    private MaterialType materialTitle;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public AbstractLoan(int id, String userName, MaterialType materialTitle, LocalDate dueDate, LocalDate returnDate) {
        if(returnDate.isBefore(dueDate)) {
            throw new InvalidDateException("ERROR: return date cannot be before due date");
        }
        this.id = id;
        this.userName = userName;
        this.materialTitle = materialTitle;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public MaterialType getMaterialTitle() {
        return materialTitle;
    }

    public void setMaterialTitle(MaterialType materialTitle) {
        this.materialTitle = materialTitle;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public int compareTo(AbstractLoan o) {
        return userName.compareTo(o.getUserName());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(getId()).append("\n");
        sb.append("User: ").append(getUserName()).append("\n");
        sb.append("Material: ").append(getMaterialTitle()).append("\n");
        sb.append("Fine: ").append(formatLine()).append("\n");
        return sb.toString();
    }
}
