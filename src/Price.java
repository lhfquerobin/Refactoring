public abstract class Price {
    public abstract int getPriceCode();

    // Refactoring 7 - Passo 5: Método tornou-se abstrato
    public abstract double getCharge(int daysRented);
}