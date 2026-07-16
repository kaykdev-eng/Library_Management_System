package model.repository;

import model.entites.AbstractLoan;

import java.util.List;

public interface LoanRepository {
    void save(AbstractLoan loan);
    AbstractLoan findById(int id);
    List<AbstractLoan> findAll();
    boolean existsById(int id);
}
