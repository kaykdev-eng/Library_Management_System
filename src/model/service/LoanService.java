package model.service;

import model.entites.AbstractLoan;
import model.entites.BookLoan;

import model.entites.MagazineLoan;
import model.enums.MaterialType;
import model.exceptions.LoanAlreadyExistsException;
import model.exceptions.LoanNotFoundException;
import model.repository.LoanRepository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.List;

public class LoanService {
    private LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }

    public void register(AbstractLoan loan) {
        if(repository.existsById(loan.getId())) {
            throw new LoanAlreadyExistsException("ID already exists");
        }
        repository.save(loan);
    }

    public AbstractLoan findById(int id) {
        return repository.findById(id);
    }

    public double totalFine() {
        double totalAmount = 0.0;
        List<AbstractLoan> loanAll = repository.findAll();
        if(loanAll.isEmpty()) {
            throw new LoanNotFoundException("Not loans found");
        }

        for(AbstractLoan loan : loanAll) {
            totalAmount +=loan.calculateFine();
        }
        return totalAmount;
    }

    public List<AbstractLoan> findAllSorted() {
        List<AbstractLoan> loanAll = repository.findAll();
        if(loanAll.isEmpty()) {
            throw new LoanNotFoundException("Not loans found");
        }
        Collections.sort(loanAll);
        return loanAll;
    }

    public void loadCSV(String path) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try(BufferedReader br = new BufferedReader(new FileReader(path))) {
            System.out.println(path);
            String line;
            while((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                int id = Integer.parseInt(fields[0]);
                String userName = fields[1];
                MaterialType materialType = MaterialType.valueOf(fields[2].toUpperCase());
                LocalDate dueDate = LocalDate.parse(fields[3], formatter);
                LocalDate returnDate = LocalDate.parse(fields[4], formatter);

                switch (materialType) {
                    case MaterialType.BOOK :
                        AbstractLoan bookLoan = new BookLoan(id, userName, materialType, dueDate, returnDate);
                        register(bookLoan);
                        break;
                    case MaterialType.MAGAZINE :
                        AbstractLoan magazineLoan = new MagazineLoan(id, userName, materialType, dueDate, returnDate);
                        register(magazineLoan);
                        break;
                    default:
                        throw new IllegalArgumentException("Illegal argument");
                }
            }
        } catch (IOException | InputMismatchException e) {
            System.out.println("ERROR:" + e.getMessage());
        }
    }
}
