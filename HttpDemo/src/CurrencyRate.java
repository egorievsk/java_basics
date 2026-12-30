public record CurrencyRate(String date, String base, String quote, double rate) {

    public String getDate() {
        return date;
    }

    public String getBase() {
        return base;
    }

    public String getQuote() {
        return quote;
    }

    public double getRate() {
        return rate;
    }
}
