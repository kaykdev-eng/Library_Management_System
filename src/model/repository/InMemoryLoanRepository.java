package model.repository;

import model.entites.AbstractLoan;
import model.exceptions.LoanNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryLoanRepository implements LoanRepository {
    private Map<Integer, AbstractLoan> loans = new HashMap<>();

    @Override
    public void save (AbstractLoan loan) {
        loans.put(loan.getId(), loan);
    }

    @Override
    public AbstractLoan findById(int id) {
        if(!loans.containsKey(id)) {
            throw new LoanNotFoundException("Loan not found");
        }
        return loans.get(id);
    }

    @Override
    public List<AbstractLoan> findAll() {
        return new ArrayList<AbstractLoan>(loans.values());
    }

    @Override
    public boolean existsById(int id) {
        return loans.containsKey(id);
    }
}
