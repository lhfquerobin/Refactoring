public abstract class Price {
    public abstract int getPriceCode();

    public abstract double getCharge(int daysRented);

    // Refactoring 7 - Passo 6: Lógica movida de Movie para Price
    public int getFrequentRenterPoints(int daysRented) {
        if ((getPriceCode() == Movie.NEW_RELEASE) && daysRented > 1)
            return 2;
        else
            return 1;
    }
}