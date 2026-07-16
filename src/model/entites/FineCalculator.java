package model.entites;

public interface FineCalculator {
    double calculateFine();

    default String formatLine() {
        return String.format("R$ %.2f", calculateFine());
    }
}
