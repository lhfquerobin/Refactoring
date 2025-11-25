public abstract class Price {
    public abstract int getPriceCode();

    public abstract double getCharge(int daysRented);

    // Refactoring 7 - Passo 7: Comportamento padrão (genérico)
    public int getFrequentRenterPoints(int daysRented) {
        return 1;
    }
}